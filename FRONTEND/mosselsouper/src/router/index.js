/**
 * router/index.ts
 *
 * Automatic routes for `./src/pages/*.vue`
 */

// Composables
import { createRouter, createWebHistory } from 'vue-router'
import Login from '@/pages/auth/Login.vue'
import Function from '@/pages/auth/Function.vue'
import Room from '@/pages/zaal/Room.vue'
import Checkout from '@/pages/kassa/Checkout.vue'
import Kitchen from '@/pages/keuken/Kitchen.vue'
import KitchenManager from '@/pages/keuken/KitchenManager.vue'
import OrderPage from '@/pages/bestelformulier/OrderPage.vue'
import FamilyDetails from "@/pages/kassa/FamilyDetails.vue";
import OrderSelected from "@/pages/zaal/OrderSelected.vue";
import Admin from "@/pages/admin/Admin.vue";
import AddItems from "@/pages/zaal/AddItems.vue";
import KitchenHistory from "@/pages/keuken/KitchenHistory.vue";

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/functie',
    name: 'Function',
    component: Function
  },
  {
    path: '/zaal',
    name: 'zaal',
    component: Room
  },
  {
    path: '/zaal/:id',
    name: 'zaaladditem',
    component: AddItems
  },
  {
    path: '/kassa',
    name: 'kassa',
    component: Checkout
  },
  {
    path: '/keuken',
    name: 'keuken',
    component: Kitchen
  },
  {
    path: '/keukenverantwoordelijke',
    name: 'keukenverantwoordelijke',
    component: KitchenManager
  },
  {
    path: '/',
    name: 'bestelformulier',
    component: OrderPage
  },
  {
    path: '/families/:id',
    name: 'FamilyDetails',
    component: FamilyDetails
  },
  {
    path: '/order/:id',
    name: 'OrderSelected',
    component: OrderSelected
  },
  {
    path: '/admin',
    name: 'Admin',
    component: Admin
  },
  {
    path: '/history',
    name: 'History',
    component: KitchenHistory
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

export default router
