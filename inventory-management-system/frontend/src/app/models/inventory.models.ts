export interface Product {
  id: number;
  name: string;
  sku: string;
  description: string;
  price: number;
  supplierId?: number;
  supplierName?: string;
  quantity: number;
  minThreshold: number;
  lowStock: boolean;
}

export interface Supplier {
  id?: number;
  name: string;
  email: string;
  phone?: string;
  address?: string;
}

export interface StockTransaction {
  id: number;
  productId: number;
  productName: string;
  productSku: string;
  type: 'STOCK_IN' | 'STOCK_OUT';
  quantity: number;
  performedBy: string;
  notes: string;
  createdAt: string;
}

export interface DashboardSummary {
  totalProducts: number;
  totalInventoryUnits: number;
  lowStockCount: number;
  lowStockProducts: Product[];
  recentTransactions: StockTransaction[];
}
