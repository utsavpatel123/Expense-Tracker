import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  selector: 'app-budget',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './budget.component.html',
  styleUrl: './budget.component.scss'
})
export class BudgetComponent {

    showBudgetModal = false;

  // Dummy category list (for dropdown)
  categories = [
    { name: 'Groceries' },
    { name: 'Rent' },
    { name: 'Entertainment' },
    { name: 'Utilities' },
  ];

  // Overview numbers
  budgetSpent = 1200;
  budgetRemaining = 1800;
  budgetTotal = 3000;

  // Circular progress values
  budgetPercentage = Math.round((this.budgetSpent / this.budgetTotal) * 100);
  budgetProgress = Math.round((this.budgetSpent / this.budgetTotal) * 565); // circle circumference ~ 2πr (r=90)

  // Dummy category budgets
  categoryBudgets = [
    { icon: '🛒', name: 'Groceries', spent: 400, budget: 600, percentage: Math.round((400 / 600) * 100), color: '#22c55e' },
    { icon: '🏠', name: 'Rent', spent: 700, budget: 1000, percentage: Math.round((700 / 1000) * 100), color: '#3b82f6' },
    { icon: '🎬', name: 'Entertainment', spent: 100, budget: 300, percentage: Math.round((100 / 300) * 100), color: '#f59e0b' },
    { icon: '💡', name: 'Utilities', spent: 0, budget: 200, percentage: 0, color: '#a855f7' },
  ];

}
