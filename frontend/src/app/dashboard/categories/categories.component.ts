import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

@Component({
  selector: 'app-categories',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './categories.component.html',
  styleUrl: './categories.component.scss'
})
export class CategoriesComponent {

  showCategoryModal: boolean = false;
  
 categories = [
   { name: 'Groceries', icon: '🛒', amount: 250, color: 'linear-gradient(135deg, #667eea, #764ba2)' },
   { name: 'Transport', icon: '🚌', amount: 120, color: 'linear-gradient(135deg, #f59e0b, #fbbf24)' },
   { name: 'Entertainment', icon: '🎬', amount: 180, color: 'linear-gradient(135deg, #10b981, #34d399)' },
   { name: 'Bills', icon: '💡', amount: 300, color: 'linear-gradient(135deg, #f97316, #fca5a5)' }
  ];
}
