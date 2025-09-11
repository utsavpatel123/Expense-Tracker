import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  selector: 'app-analytics',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './analytics.component.html',
  styleUrl: './analytics.component.scss'
})
export class AnalyticsComponent {
  // Spending trend dummy data
  trendData = [
    { month: 'Jan', percentage: 40 },
    { month: 'Feb', percentage: 55 },
    { month: 'Mar', percentage: 70 },
    { month: 'Apr', percentage: 65 },
    { month: 'May', percentage: 85 },
    { month: 'Jun', percentage: 50 }
  ];

  // Top categories dummy data
  topCategories = [
    { name: 'Food & Drinks', icon: '🍔', color: '#f87171', amount: 450, transactions: 12 },
    { name: 'Transport', icon: '🚌', color: '#60a5fa', amount: 300, transactions: 8 },
    { name: 'Shopping', icon: '🛍️', color: '#a78bfa', amount: 520, transactions: 6 },
    { name: 'Entertainment', icon: '🎬', color: '#facc15', amount: 200, transactions: 5 }
  ];
}
