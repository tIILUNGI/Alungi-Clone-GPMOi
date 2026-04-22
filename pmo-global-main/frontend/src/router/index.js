import { createRouter, createWebHistory } from 'vue-router';
import SignIn from '../views/auth/SignIn.vue';
import Register from '../views/auth/Register.vue';
import Dashboard from '../views/app/Dashboard.vue';
import AdminOverview from '../views/admin/AdminOverview.vue';
import VerifyCertificate from '../views/public/VerifyCertificate.vue';
import Simulator from '../views/app/Simulator.vue';
import Profile from '../views/app/Profile.vue';
import MyApplications from '../views/app/MyApplications.vue';
import AvailableCertifications from '../views/app/AvailableCertifications.vue';
import Exams from '../views/app/Exams.vue';
import ExamPlayer from '../views/app/ExamPlayer.vue';
import ExamResult from '../views/app/ExamResult.vue';
import Certificates from '../views/app/Certificates.vue';
import Notifications from '../views/app/Notifications.vue';
import Settings from '../views/app/Settings.vue';
import Users from '../views/admin/Users.vue';
import UserDetail from '../views/admin/UserDetail.vue';
import CertificationsAdmin from '../views/admin/CertificationsAdmin.vue';
import Questions from '../views/admin/Questions.vue';
import QuestionCreate from '../views/admin/QuestionCreate.vue';
import QuestionEdit from '../views/admin/QuestionEdit.vue';
import QuestionPreview from '../views/admin/QuestionPreview.vue';
import ExamTemplates from '../views/admin/ExamTemplates.vue';
import ExamTemplateCreate from '../views/admin/ExamTemplateCreate.vue';
import ExamTemplateEdit from '../views/admin/ExamTemplateEdit.vue';
import ExamTemplatePreview from '../views/admin/ExamTemplatePreview.vue';
import ExamApplications from '../views/admin/ExamApplications.vue';
import ExamApplicationDetail from '../views/admin/ExamApplicationDetail.vue';
import Sessions from '../views/admin/Sessions.vue';
import Attempts from '../views/admin/AttemptMonitor.vue';
import CertificatesAdmin from '../views/admin/CertificatesAdmin.vue';
import CertificationApplication from '../views/app/CertificationApplication.vue';
import CertificationDetailApp from '../views/app/CertificationDetailApp.vue';
import EmailVerification from '../views/auth/EmailVerification.vue';
import VerifyEmail from '../views/auth/VerifyEmail.vue';
import ForgotPassword from '../views/auth/ForgotPassword.vue';
import ResetPassword from '../views/auth/ResetPassword.vue';
import CertificationPreview from '../views/admin/CertificationPreview.vue';
import CertificationCreate from '../views/admin/CertificationCreate.vue';
import CertificationEdit from '../views/admin/CertificationEdit.vue';
import ElearningCourses from '../views/app/ElearningCourses.vue';
import ElearningCourseDetail from '../views/app/ElearningCourseDetail.vue';
import ElearningCoursesAdmin from '../views/admin/elearning/ElearningCoursesAdmin.vue';
import ElearningCourseCreate from '../views/admin/elearning/ElearningCourseCreate.vue';
import ElearningCourseDetailAdmin from '../views/admin/elearning/ElearningCourseDetail.vue';
import PartnersAdmin from '../views/admin/PartnersAdmin.vue';
import PartnerDetail from '../views/admin/PartnerDetail.vue';
import InsightsAdmin from '../views/admin/insights/InsightsAdmin.vue';
import InsightCreate from '../views/admin/insights/InsightCreate.vue';
import InsightEdit from '../views/admin/insights/InsightEdit.vue';
import InsightDetail from '../views/admin/insights/InsightDetail.vue';
import AuthorsAdmin from '../views/admin/insights/AuthorsAdmin.vue';
import NewsletterAdmin from '../views/admin/insights/NewsletterAdmin.vue';
import Membership from '../views/app/Membership.vue';
import MembershipsAdmin from '../views/admin/MembershipsAdmin.vue';

const routes = [
  { path: '/', name: 'root', component: SignIn, meta: { layout: 'auth' } },
  
  // Auth routes
  { path: '/auth/sign-in', name: 'sign-in', component: SignIn, meta: { layout: 'auth' } },
  { path: '/auth/register', name: 'register', component: Register, meta: { layout: 'auth' } },
  { path: '/auth/email-verification', name: 'email-verification', component: EmailVerification, meta: { layout: 'auth' } },
  { path: '/auth/verify/:token', name: 'verify-email', component: VerifyEmail, meta: { layout: 'auth' } },
  { path: '/auth/forgot-password', name: 'forgot-password', component: ForgotPassword, meta: { layout: 'auth' } },
  { path: '/auth/reset-password', name: 'reset-password', component: ResetPassword, meta: { layout: 'auth' } },
  
  // Public routes
  { path: '/verify/:serial', name: 'verify-certificate', component: VerifyCertificate, meta: { layout: 'public' } },
  
  // App routes (authenticated users)
  { path: '/app', meta: { requiresAuth: true, layout: 'app' }, children: [
    { path: '', name: 'dashboard', component: Dashboard },
    { path: 'profile', name: 'profile', component: Profile },
    { path: 'apply', name: 'certification-apply', component: CertificationApplication },
    { path: 'available-certifications', name: 'available-certifications', component: AvailableCertifications },
    { path: 'certification/:id', name: 'certification-detail-app', component: CertificationDetailApp },
    { path: 'my-applications', name: 'my-applications', component: MyApplications },
    { path: 'simulator', name: 'simulator', component: Simulator },
    { path: 'simulator/:attemptId', name: 'practice-session', component: () => import('../views/app/PracticeSession.vue') },
    { path: 'simulator/:id/result', name: 'practice-result', component: () => import('../views/app/PracticeResult.vue') },
    { path: 'exams', name: 'exams', component: Exams },
  { path: 'exams/:id/result', name: 'exam-result', component: ExamResult },
    { path: 'certificates', name: 'certificates', component: Certificates },
    { path: 'notifications', name: 'notifications', component: Notifications },
    { path: 'settings', name: 'settings', component: Settings },
    { path: 'elearning', name: 'elearning', component: ElearningCourses },
    { path: 'elearning/:courseId', name: 'elearning-detail', component: ElearningCourseDetail },
    { path: 'membership', name: 'membership', component: Membership }
    ]
  },
  {
    path: '/exam/:attemptId?',
    name: 'exam-play',
    component: ExamPlayer,
    meta: { requiresAuth: true, layout: 'exam' }
  },
  {
    path: '/app/exams/:attemptId/play',
    redirect: (to) => ({
      name: 'exam-play',
      params: to.params?.attemptId ? { attemptId: to.params.attemptId } : {},
      query: to.query
    })
  },
  
  // Admin routes
  { path: '/admin', meta: { requiresAuth: true, requiresAdmin: true, layout: 'app' }, children: [
    { path: '', name: 'admin-overview', component: AdminOverview },
  { path: 'users', name: 'admin-users', component: Users },
  { path: 'users/:id', name: 'admin-user-detail', component: UserDetail },
    { path: 'certifications', name: 'admin-certs', component: CertificationsAdmin },
    { path: 'questions', name: 'admin-questions', component: Questions },
    { path: 'questions/new', name: 'admin-questions-new', component: QuestionCreate },
    { path: 'questions/:id', name: 'admin-questions-view', component: QuestionPreview },
    { path: 'questions/:id/edit', name: 'admin-questions-edit', component: QuestionEdit },
    { path: 'templates', name: 'admin-templates', component: ExamTemplates },
    { path: 'templates/new', name: 'admin-templates-new', component: ExamTemplateCreate },
    { path: 'templates/:id', name: 'admin-templates-view', component: ExamTemplatePreview },
    { path: 'templates/:id/edit', name: 'admin-templates-edit', component: ExamTemplateEdit },
  { path: 'applications', name: 'admin-applications', component: ExamApplications },
    { path: 'applications/:id', name: 'admin-application-detail', component: ExamApplicationDetail },
    { path: 'sessions', name: 'admin-sessions', component: Sessions },
    { path: 'attempts', name: 'admin-attempts', component: Attempts },
    { path: 'certificates', name: 'admin-certificates', component: CertificatesAdmin },
    { path: 'certifications/new', name: 'admin-certs-new', component: CertificationCreate },
    { path: 'certifications/:id', name: 'admin-certs-view', component: CertificationPreview },
    { path: 'certifications/:id/edit', name: 'admin-certs-edit', component: CertificationEdit },
    { path: 'elearning', name: 'admin-elearning', component: ElearningCoursesAdmin },
    { path: 'elearning/new', name: 'admin-elearning-new', component: ElearningCourseCreate },
    { path: 'elearning/courses/:courseId', name: 'admin-elearning-course', component: ElearningCourseDetailAdmin },
    { path: 'partners', name: 'admin-partners', component: PartnersAdmin },
    { path: 'partners/:id', name: 'admin-partner-detail', component: PartnerDetail },
    { path: 'insights', name: 'admin-insights', component: InsightsAdmin },
    { path: 'insights/new', name: 'admin-insights-new', component: InsightCreate },
    { path: 'insights/:id', name: 'admin-insights-view', component: InsightDetail },
    { path: 'insights/:id/edit', name: 'admin-insights-edit', component: InsightEdit },
    { path: 'authors', name: 'admin-authors', component: AuthorsAdmin },
    { path: 'newsletter', name: 'admin-newsletter', component: NewsletterAdmin },
    { path: 'memberships', name: 'admin-memberships', component: MembershipsAdmin }
  ] }
];

import { useAuthStore } from '../stores/auth';
import { useUiStore } from '../stores/ui';
const router = createRouter({ 
  history: createWebHistory(), 
  routes,
  scrollBehavior(to, from, savedPosition) {
    // If there's a saved position (back/forward), use it
    if (savedPosition) {
      return savedPosition
    }
    // Always scroll to top for new navigation
    return { top: 0, behavior: 'smooth' }
  }
});

router.beforeEach(async (to) => {
  const auth = useAuthStore();
  const ui = useUiStore();
  const targetProtected = to.matched.some((record) => record.meta?.requiresAuth);
  if (targetProtected) {
    ui.beginRouteTransition();
  } else {
    ui.endRouteTransition();
  }
  const isAuthenticated = auth.isAuthenticated();
  const isEmailVerified = auth.user?.emailVerified !== false;

  if (to.path === '/') {
    if (isAuthenticated) {
      if (!isEmailVerified) {
        return {
          name: 'email-verification',
          query: { email: auth.user?.email || '' }
        };
      }
      return auth.isAdmin() ? { name: 'admin-overview' } : { name: 'dashboard' };
    }

    return { name: 'sign-in' };
  }

  if (isAuthenticated && !isEmailVerified && !['email-verification', 'verify-email'].includes(to.name)) {
    return {
      name: 'email-verification',
      query: { email: auth.user?.email || '' }
    };
  }

  if (isAuthenticated && isEmailVerified && ['sign-in', 'register', 'email-verification', 'verify-email', 'forgot-password', 'reset-password'].includes(to.name)) {
    return auth.isAdmin() ? { name: 'admin-overview' } : { name: 'dashboard' };
  }
  
  // Check if route requires authentication
  if (to.meta.requiresAuth) {
    // Basic auth check first
    if (!isAuthenticated) {
      auth.clearAuth();
      return { 
        name: 'sign-in', 
        query: { redirect: encodeURIComponent(to.fullPath) }
      };
    }
    
    // For authenticated routes, validate token is still valid
    // But only if app has been initialized to avoid redundant checks
    if (ui.appInitialized) {
      try {
        // Try to validate the token by checking profile
        await auth.refreshProfile();
      } catch (error) {
        // Token is invalid, clear auth and redirect
        console.warn('Token validation failed during navigation:', error);
        auth.clearAuth();
        return { 
          name: 'sign-in', 
          query: { redirect: encodeURIComponent(to.fullPath) }
        };
      }
    }
  }
  
  // Check admin access
  if (to.meta.requiresAdmin && !auth.isAdmin()) {
    return isAuthenticated ? { name: 'dashboard' } : { name: 'sign-in' };
  }
  
  // Check if user needs to complete profile (onboarding)
  // Admins are exempt from profile completion requirements
  if (auth.user && !auth.isAdmin() && to.name !== 'profile' && to.path.startsWith('/app')) {
    // Check if profile is incomplete (this would come from the user profile data)
    if (auth.user.profileCompleted === false) {
      return { name: 'profile', query: { onboarding: 'true' } };
    }
  }

  // If user is admin and tries to access the user dashboard root, redirect to admin overview
  if (isAuthenticated && auth.isAdmin() && (to.path === '/app' || to.name === 'dashboard')) {
    return { name: 'admin-overview' };
  }

  // E-learning access validation is handled by backend
  // Backend service (ElearningAccessService) validates user has valid exam assignment
  // Frontend just needs to allow access if user is authenticated
  if (to.name === 'elearning' || to.name === 'elearning-detail') {
    if (!isAuthenticated) {
      return { 
        name: 'sign-in', 
        query: { redirect: encodeURIComponent(to.fullPath) }
      };
    }

    // Admin cannot access learner e-learning - redirect to admin panel
    if (auth.isAdmin()) {
      return { name: 'admin-overview' };
    }
    
    // Access validation delegated to backend via ElearningLearnerService
    // listLearnerCourses() filters courses based on user access
    // User will see empty state if they don't have valid assignments
  }
});

router.afterEach(() => {
  const ui = useUiStore();
  ui.endRouteTransition();
});

router.onError(() => {
  const ui = useUiStore();
  ui.endRouteTransition();
});

export default router;
