import { Component, OnInit } from '@angular/core';
import { ApiService } from '../../services/api.service';
import { Product, StockTransaction } from '../../models/inventory.models';

@Component({
  selector: 'app-inventory',
  template: `
    <h2>Stock Movement</h2>
    <div class="card">
      <select [(ngModel)]="productId">
        <option [ngValue]="0">Select Product</option>
        <option *ngFor="let p of products" [ngValue]="p.id">{{ p.name }} ({{ p.sku }}) - Qty: {{ p.quantity }}</option>
      </select>
      <input [(ngModel)]="quantity" type="number" min="1" placeholder="Quantity" />
      <input [(ngModel)]="notes" placeholder="Notes" />
      <button (click)="move('IN')">Stock In</button>
      <button class="danger" style="margin-left:8px;" (click)="move('OUT')">Stock Out</button>
      <p *ngIf="message" style="margin-top:8px;">{{ message }}</p>
    </div>

    <div class="card">
      <h3>Transaction History</h3>
      <table>
        <thead><tr><th>Product</th><th>Type</th><th>Qty</th><th>By</th><th>Notes</th></tr></thead>
        <tbody>
          <tr *ngFor="let tx of transactions">
            <td>{{ tx.productName }} ({{ tx.productSku }})</td>
            <td>{{ tx.type }}</td>
            <td>{{ tx.quantity }}</td>
            <td>{{ tx.performedBy }}</td>
            <td>{{ tx.notes }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class InventoryComponent implements OnInit {
  products: Product[] = [];
  transactions: StockTransaction[] = [];
  productId = 0;
  quantity = 1;
  notes = '';
  message = '';

  constructor(private api: ApiService) {}

  ngOnInit(): void { this.refresh(); }

  refresh(): void {
    this.api.getProducts().subscribe(p => this.products = p);
    this.api.getTransactions().subscribe(t => this.transactions = t);
  }

  move(direction: 'IN' | 'OUT'): void {
    if (!this.productId || this.quantity < 1) return;
    const obs = direction === 'IN'
      ? this.api.stockIn(this.productId, this.quantity, this.notes)
      : this.api.stockOut(this.productId, this.quantity, this.notes);

    obs.subscribe({
      next: () => {
        this.message = `Stock ${direction} recorded successfully.`;
        this.notes = '';
        this.refresh();
      },
      error: err => {
        this.message = err?.error?.message || 'Operation failed.';
      }
    });
  }
}
