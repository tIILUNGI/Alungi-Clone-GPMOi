// Mock data for offline/frontend-only development
export const mockData = {
  '/api/auth/login': {
    token: 'mock-jwt-token',
    refreshToken: 'mock-refresh-token',
    user: {
      id: 1,
      name: 'Senior Developer',
      email: 'senior@ailungi.com',
      role: 'ADMIN',
      emailVerified: true
    }
  },
  '/api/users/me/profile': {
    id: 1,
    name: 'Senior Developer',
    email: 'senior@ailungi.com',
    role: 'ADMIN',
    avatarUrl: null
  },
  '/api/certifications/search': {
    content: [
      { id: 1, title: 'Academia Ilungi Certified Professional', level: 'Level 1', description: 'Core certification' },
      { id: 2, title: 'Academia Ilungi Advanced Master', level: 'Level 3', description: 'Expert level' }
    ],
    totalElements: 2
  },
  '/api/dashboard/stats': {
    activeCertifications: 2,
    completedCourses: 5,
    pendingExams: 1
  }
};

export default mockData;
