import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';

interface Expense {
  id: number;
  amount: number;
  category: string;
  date: string;
  description: string;
}
@Component({
  selector: 'app-expense',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './expense.component.html',
  styleUrl: './expense.component.scss'
})
export class ExpenseComponent {

 expenses: Expense[] = [
    { id: 1, amount: 1200, category: 'Food', date: '2025-09-10', description: 'Pizza with friends' },
    { id: 2, amount: 500, category: 'Travel', date: '2025-09-08', description: 'Auto fare' },
  ];


 showExpenseModal = false;

  // Toggle function
  toggleExpenseModal() {
    this.showExpenseModal = !this.showExpenseModal;
  }

  // Form submit function
  onSubmit(form: any) {
    if (form.valid) {
      console.log('Form Data:', form.value);
      this.showExpenseModal = false; // modal band kar do submit ke baad
    }
  }

}
