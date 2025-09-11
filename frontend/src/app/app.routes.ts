import { Routes } from '@angular/router';

export const router: Routes = [

    // Landing Page Routing
    { path: '' , loadComponent: () => import('./home/home.component').then(e => e.HomeComponent), pathMatch: "full"},

    // User Dashboard Routing
    { path: "dashboard", loadChildren: () => import('./dashboard/dashboard.routing').then(e => e.DashboardRouting) },


    // For User Not Found
    { path: "404", loadComponent: () => import('./user-not-found/user-not-found.component').then(e => e.UserNotFoundComponent) },
    { path: "**", redirectTo: "/404" }
    
]
