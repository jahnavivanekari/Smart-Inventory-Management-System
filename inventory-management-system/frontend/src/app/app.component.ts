import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  template: `
    <nav>
      <span style="color:#fff;font-weight:bold;margin-right:16px;">Inventory MS</span>
      <a routerLink="/dashboard" routerLinkActive="active">Dashboard</a>
      <a routerLink="/products" routerLinkActive="active">Products</a>
      <a routerLink="/suppliers" routerLinkActive="active">Suppliers</a>
      <a routerLink="/inventory" routerLinkActive="active">Stock Movement</a>
    </nav>
    <div class="container">
      <router-outlet></router-outlet>
    </div>
  `
})
export class AppComponent {}
