import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { DashboardSummary, Product, StockTransaction, Supplier } from '../models/inventory.models';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly baseUrl = 'http://localhost:8080/api';

  // Default dev credentials (admin / admin123). Replace with login form in production.
  private readonly authHeaders = new HttpHeaders({
    Authorization: 'Basic ' + btoa('admin:admin123')
  });

  constructor(private http: HttpClient) {}

  getDashboardSummary(): Observable<DashboardSummary> {
    return this.http.get<DashboardSummary>(`${this.baseUrl}/dashboard/summary`, { headers: this.authHeaders });
  }

  getProducts(): Observable<Product[]> {
    return this.http.get<Product[]>(`${this.baseUrl}/products`, { headers: this.authHeaders });
  }

  searchProducts(name: string): Observable<Product[]> {
    return this.http.get<Product[]>(`${this.baseUrl}/products/search?name=${encodeURIComponent(name)}`, { headers: this.authHeaders });
  }

  createProduct(payload: any): Observable<Product> {
    return this.http.post<Product>(`${this.baseUrl}/products`, payload, { headers: this.authHeaders });
  }

  deleteProduct(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/products/${id}`, { headers: this.authHeaders });
  }

  getSuppliers(): Observable<Supplier[]> {
    return this.http.get<Supplier[]>(`${this.baseUrl}/suppliers`, { headers: this.authHeaders });
  }

  createSupplier(payload: Supplier): Observable<Supplier> {
    return this.http.post<Supplier>(`${this.baseUrl}/suppliers`, payload, { headers: this.authHeaders });
  }

  stockIn(productId: number, quantity: number, notes: string): Observable<Product> {
    return this.http.post<Product>(`${this.baseUrl}/inventory/stock-in`, { productId, quantity, notes }, { headers: this.authHeaders });
  }

  stockOut(productId: number, quantity: number, notes: string): Observable<Product> {
    return this.http.post<Product>(`${this.baseUrl}/inventory/stock-out`, { productId, quantity, notes }, { headers: this.authHeaders });
  }

  getTransactions(): Observable<StockTransaction[]> {
    return this.http.get<StockTransaction[]>(`${this.baseUrl}/inventory/transactions`, { headers: this.authHeaders });
  }
}
