import { Routes } from "@angular/router";


export const DashboardRouting: Routes = [

    {
        path: "", loadComponent: () => import('./dashboard-routing/dashboard-routing.component').then(e => e.DashboardRoutingComponent),

        children: [
             { path: "main", loadComponent: () => import('./main/main.component').then(e => e.MainComponent)},
             { path: "expense", loadComponent: () => import('./expense/expense.component').then(e => e.ExpenseComponent)},
             { path: "income", loadComponent: () => import('./income/income.component').then(e => e.IncomeComponent)},
             { path: "budget", loadComponent: () => import('./budget/budget.component').then(e => e.BudgetComponent)},
             { path: "analytics", loadComponent: () => import('./analytics/analytics.component').then(e => e.AnalyticsComponent)},
             { path: "accounts", loadComponent: () => import('./accounts/accounts.component').then(e => e.AccountsComponent)},
             { path: "reports", loadComponent: () => import('./reports/reports.component').then(e => e.ReportsComponent)},
             { path: "categories", loadComponent: () => import('./categories/categories.component').then(e => e.CategoriesComponent)},
             { path: "setting", loadComponent: () => import('./setting/setting.component').then(e => e.SettingComponent)},
             { path: "support", loadComponent: () => import('./support/support.component').then(e => e.SupportComponent)},
        ]
    }

]