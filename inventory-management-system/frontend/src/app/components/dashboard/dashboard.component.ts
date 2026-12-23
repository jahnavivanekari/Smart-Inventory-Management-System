import { Component, OnInit } from '@angular/core';
import { ApiService } from '../../services/api.service';
import { DashboardSummary } from '../../models/inventory.models';

@Component({
  selector: 'app-dashboard',
  template: `
    <h2>Dashboard</h2>
    <div *ngIf="summary">
      <div class="grid">
        <div class="card"><h3>Total Products</h3><p style="font-size:28px;margin:0;">{{ summary.totalProducts }}</p></div>
        <div class="card"><h3>Total Inventory Units</h3><p style="font-size:28px;margin:0;">{{ summary.totalInventoryUnits }}</p></div>
        <div class="card"><h3>Low Stock Alerts</h3><p style="font-size:28px;margin:0;" class="low-stock">{{ summary.lowStockCount }}</p></div>
      </div>

      <div class="card">
        <h3>Low Stock Products</h3>
        <table *ngIf="summary.lowStockProducts.length; else noLow">
          <thead><tr><th>SKU</th><th>Name</th><th>Available</th><th>Min Threshold</th></tr></thead>
          <tbody>
            <tr *ngFor="let p of summary.lowStockProducts">
              <td>{{ p.sku }}</td><td>{{ p.name }}</td><td class="low-stock">{{ p.quantity }}</td><td>{{ p.minThreshold }}</td>
            </tr>
          </tbody>
        </table>
        <ng-template #noLow><p>All products are sufficiently stocked.</p></ng-template>
      </div>

      <div class="card">
        <h3>Recent Transactions</h3>
        <table>
          <thead><tr><th>Product</th><th>Type</th><th>Qty</th><th>By</th><th>Notes</th></tr></thead>
          <tbody>
            <tr *ngFor="let tx of summary.recentTransactions">
              <td>{{ tx.productName }} ({{ tx.productSku }})</td>
              <td>{{ tx.type }}</td>
              <td>{{ tx.quantity }}</td>
              <td>{{ tx.performedBy }}</td>
              <td>{{ tx.notes }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  `
})
export class DashboardComponent implements OnInit {
  summary?: DashboardSummary;
  constructor(private api: ApiService) {}
  ngOnInit(): void {
    this.api.getDashboardSummary().subscribe(data => this.summary = data);
  }
}
