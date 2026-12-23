import { Component, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Supplier } from '../../models/inventory.models';

@Component({
  selector: 'app-suppliers',
  template: `
    <h2>Suppliers</h2>
    <div class="card">
      <h3>Add Supplier</h3>
      <form [formGroup]="form" (ngSubmit)="submit()">
        <input formControlName="name" placeholder="Name" />
        <input formControlName="email" placeholder="Email" />
        <input formControlName="phone" placeholder="Phone" />
        <input formControlName="address" placeholder="Address" />
        <button type="submit" [disabled]="form.invalid">Add Supplier</button>
      </form>
    </div>

    <div class="card">
      <table>
        <thead><tr><th>Name</th><th>Email</th><th>Phone</th><th>Address</th></tr></thead>
        <tbody>
          <tr *ngFor="let s of suppliers">
            <td>{{ s.name }}</td><td>{{ s.email }}</td><td>{{ s.phone }}</td><td>{{ s.address }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class SuppliersComponent implements OnInit {
  suppliers: Supplier[] = [];
  form = this.fb.group({
    name: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    phone: [''],
    address: ['']
  });

  constructor(private fb: FormBuilder, private api: ApiService) {}

  ngOnInit(): void { this.load(); }
  load(): void { this.api.getSuppliers().subscribe(s => this.suppliers = s); }

  submit(): void {
    if (this.form.invalid) return;
    this.api.createSupplier(this.form.value as Supplier).subscribe(() => {
      this.form.reset();
      this.load();
    });
  }
}
