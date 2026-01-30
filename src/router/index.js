import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/admin',
    name: 'Admin',
    component: () => import('../views/Admin/Layout.vue'),
    children: [
      {
        path: 'dashboard',
        name: 'AdminDashboard',
        component: () => import('../views/Admin/Dashboard.vue')
      },
      {
        path: 'students',
        name: 'AdminStudents',
        component: () => import('../views/Admin/Students.vue')
      },
      {
        path: 'courses',
        name: 'AdminCourses',
        component: () => import('../views/Admin/Courses.vue')
      },
      {
        path: 'scores',
        name: 'AdminScores',
        component: () => import('../views/Admin/Scores.vue')
      },
      {
        path: 'users',
        name: 'AdminUsers',
        component: () => import('../views/Admin/Users.vue')
      }
    ]
  },
  {
    path: '/student',
    name: 'Student',
    component: () => import('../views/Student/Layout.vue'),
    children: [
      {
        path: 'dashboard',
        name: 'StudentDashboard',
        component: () => import('../views/Student/Dashboard.vue')
      },
      {
        path: 'courses',
        name: 'StudentCourses',
        component: () => import('../views/Student/Courses.vue')
      },
      {
        path: 'scores',
        name: 'StudentScores',
        component: () => import('../views/Student/Scores.vue')
      },
      {
        path: 'profile',
        name: 'StudentProfile',
        component: () => import('../views/Student/Profile.vue')
      }
    ]
  },
  {
    path: '/teacher',
    name: 'Teacher',
    component: () => import('../views/Teacher/Layout.vue'),
    children: [
      {
        path: 'dashboard',
        name: 'TeacherDashboard',
        component: () => import('../views/Teacher/Dashboard.vue')
      },
      {
        path: 'courses',
        name: 'TeacherCourses',
        component: () => import('../views/Teacher/Courses.vue')
      },
      {
        path: 'scores',
        name: 'TeacherScores',
        component: () => import('../views/Teacher/Scores.vue')
      },
      {
        path: 'students',
        name: 'TeacherStudents',
        component: () => import('../views/Teacher/Students.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
