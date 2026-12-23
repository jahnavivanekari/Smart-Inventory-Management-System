import { Component, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Product, Supplier } from '../../models/inventory.models';

@Component({
  selector: 'app-products',
  template: `
    <h2>Products</h2>
    <div class="card">
      <h3>Add Product</h3>
      <form [formGroup]="form" (ngSubmit)="submit()">
        <input formControlName="name" placeholder="Name" />
        <input formControlName="sku" placeholder="SKU" />
        <input formControlName="description" placeholder="Description" />
        <input formControlName="price" type="number" placeholder="Price" />
        <input formControlName="quantity" type="number" placeholder="Quantity" />
        <input formControlName="minThreshold" type="number" placeholder="Min Threshold" />
        <select formControlName="supplierId">
          <option [ngValue]="null">Select Supplier</option>
          <option *ngFor="let s of suppliers" [ngValue]="s.id">{{ s.name }}</option>
        </select>
        <button type="submit" [disabled]="form.invalid">Add</button>
      </form>
    </div>

    <div class="card">
      <input [(ngModel)]="searchTerm" (ngModelChange)="onSearch()" placeholder="Search by name or SKU..." style="width:280px;" />
      <table>
        <thead><tr><th>SKU</th><th>Name</th><th>Price</th><th>Supplier</th><th>Qty</th><th>Status</th><th>Action</th></tr></thead>
        <tbody>
          <tr *ngFor="let p of products">
            <td>{{ p.sku }}</td><td>{{ p.name }}</td><td>{{ p.price }}</td>
            <td>{{ p.supplierName || '-' }}</td><td>{{ p.quantity }}</td>
            <td [class.low-stock]="p.lowStock">{{ p.lowStock ? 'LOW' : 'OK' }}</td>
            <td><button class="danger" (click)="remove(p.id)">Delete</button></td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class ProductsComponent implements OnInit {
  products: Product[] = [];
  suppliers: Supplier[] = [];
  searchTerm = '';

  form = this.fb.group({
    name: ['', Validators.required],
    sku: ['', Validators.required],
    description: [''],
    price: [0, [Validators.required, Validators.min(0.01)]],
    quantity: [0, [Validators.required, Validators.min(0)]],
    minThreshold: [5, [Validators.required, Validators.min(0)]],
    supplierId: [null as number | null]
  });

  constructor(private fb: FormBuilder, private api: ApiService) {}

  ngOnInit(): void {
    this.load();
    this.api.getSuppliers().subscribe(s => this.suppliers = s);
  }

  load(): void {
    this.api.getProducts().subscribe(p => this.products = p);
  }

  onSearch(): void {
    if (!this.searchTerm.trim()) { this.load(); return; }
    this.api.searchProducts(this.searchTerm).subscribe(p => this.products = p);
  }

  submit(): void {
    if (this.form.invalid) return;
    this.api.createProduct(this.form.value).subscribe(() => {
      this.form.reset({ price: 0, quantity: 0, minThreshold: 5, supplierId: null });
      this.load();
    });
  }

  remove(id: number): void {
    this.api.deleteProduct(id).subscribe(() => this.load());
  }
}
