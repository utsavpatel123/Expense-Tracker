import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  selector: 'app-reports',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './reports.component.html',
  styleUrl: './reports.component.scss'
})
export class ReportsComponent {
 reports = [
    {
      title: 'Monthly Expense Report',
      description: 'Detailed breakdown of all your monthly spending across categories.',
      icon: '📊',
      color: '#3B82F6' // blue
    },
    {
      title: 'Income Report',
      description: 'Track and analyze all your income sources and trends over time.',
      icon: '💰',
      color: '#10B981' // green
    },
    {
      title: 'Investment Report',
      description: 'Overview of your investments, profits, and portfolio health.',
      icon: '📈',
      color: '#F59E0B' // amber
    },
    {
      title: 'Savings Report',
      description: 'Insights on your savings goals and progress achieved this year.',
      icon: '🏦',
      color: '#6366F1' // indigo
    }
  ];
}
