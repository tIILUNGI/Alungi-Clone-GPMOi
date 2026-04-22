// Backend-only API abstraction
import http from './http';

export default {
  async login(email, password) { 
    try {
      const { data } = await http.post('/api/auth/login', { email, password }, { skipAutoToast: true }); 
      return data; 
    } catch (error) {
      // Re-throw with the original error structure for auth store to handle
      throw error;
    }
  },
  async register(name, email, password) { const { data } = await http.post('/api/auth/register', { name, email, password }); return data; },
  async logout(refreshToken){ try { await http.post('/api/auth/logout', { refreshToken }); } catch {/* ignore */} },
  async me(){ 
    try { 
      const { data } = await http.get('/api/users/me/profile'); 
      return data; 
    } catch (error) {
      // If it's an auth error, don't return null silently
      if (error.response && (error.response.status === 401 || error.response.status === 403)) {
        throw error;
      }
      return null; 
    } 
  },
  async updateProfile(patch){ try { const { data } = await http.put('/api/users/me/profile', patch); return data; } catch { throw new Error('profile-update-failed'); } },
  async getCertifications(params={}) { 
    // Mantém compatibilidade de assinatura, mas delega para o endpoint moderno de busca
    const { page=0, size=20, q='', level='' } = params;
    const { data } = await http.get('/api/certifications/search', {
      params: {
        query: q || null,
        level: level || null,
        page,
        size,
        sort: 'title',
        direction: 'asc'
      }
    });
    return data;
  },
  
  // Enhanced search for certifications
  async searchCertifications(searchRequest) {
    const { query, level, page, size, sort, direction } = searchRequest;
    const { data } = await http.get('/api/certifications/search', {
      params: {
        query,
        level,
        page,
        size,
        sort,
        direction
      }
    });
    return data;
  },
  
  // Get active certifications with pagination
  async getActiveCertifications(params = {}) {
    const { page = 0, size = 10, sort = 'title', direction = 'asc' } = params;
    const { data } = await http.get('/api/certifications/active', {
      params: { page, size, sort, direction }
    });
    return data;
  },
  
  // [Removed: Featured certifications endpoint]
  
  // Get certifications by category
  async getCertificationsByCategory(categoryId, params = {}) {
    const { page = 0, size = 20 } = params;
    const { data } = await http.get(`/api/certifications/category/${categoryId}`, {
      params: { page, size }
    });
    return data;
  },
  
  // Get certification statistics
  async getCertificationStatistics() {
    const { data } = await http.get('/api/certifications/stats');
    return {
      total: data.totalCertifications,
      active: data.activeCertifications,
      professionals: data.totalCertifiedUsers
    };
  },
  
  // Get certifications available for user application (filters out active applications)
  async getAvailableCertificationsForApplication(userId, params = {}) {
    const { page = 0, size = 20 } = params;
    const { data } = await http.get('/api/certifications/available-for-application', {
      params: { userId, page, size }
    });
    return data;
  },
  
  async getCertification(id){ 
    const { data } = await http.get(`/api/certifications/${id}`); 
    return data; 
  },
  
  // Get detailed certification info (usa o mesmo endpoint)
  async getCertificationDetail(id) {
    const { data } = await http.get(`/api/certifications/${id}`);
    return data;
  },
  
  // Exam templates
  async getExamTemplates(params = {}) {
    const {
      certificationId,
      page = 0,
      size = 20,
      sort = 'createdAt',
      direction = 'desc'
    } = params;

    if (certificationId) {
      const { data } = await http.get(`/api/exam-templates/by-certification/${certificationId}`);
      return data.data || data;
    }

    const { data } = await http.get('/api/exam-templates', {
      params: { page, size, sort, direction }
    });
    return data.data || data;
  },
  async getExamTemplate(id) {
    const { data } = await http.get(`/api/exam-templates/${id}`);
    return data.data || data;
  },
  async createExamTemplate(payload) {
    const { data } = await http.post('/api/exam-templates', payload, { skipAutoToast: true });
    return data.data || data;
  },
  async updateExamTemplate(id, payload) {
    const { data } = await http.put(`/api/exam-templates/${id}`, payload, { skipAutoToast: true });
    return data.data || data;
  },
  async deactivateExamTemplate(id) {
    await http.delete(`/api/exam-templates/${id}`);
  },
  async activateExamTemplate(id) {
    const { data } = await http.patch(`/api/exam-templates/${id}/activate`, {}, { skipAutoToast: true });
    return data.data || data;
  },
  async validateExamTemplateDistribution(payload) {
    const { data } = await http.post('/api/exam-templates/validate', payload);
    return data.data || data;
  },
  
  // Exam sessions
  async getExamSessions(params = {}) {
    const {
      page = 0,
      size = 20,
      sort = 'scheduledDate',
      direction = 'desc',
      status,
      certificationId
    } = params;

    let endpoint = '/api/exam-sessions';
    if (status) {
      endpoint = `/api/exam-sessions/status/${status}`;
    } else if (certificationId) {
      endpoint = `/api/exam-sessions/certification/${certificationId}`;
    }

    const { data } = await http.get(endpoint, {
      params: { page, size, sort: `${sort},${direction}` }
    });
    return data.data || data;
  },
  async getExamSession(id) {
    const { data } = await http.get(`/api/exam-sessions/${id}`);
    return data.data || data;
  },
  async createExamSession(payload) {
    const normalizedPayload = {
      ...payload,
      scheduledDate: payload?.scheduledDate
        ? new Date(payload.scheduledDate).toISOString()
        : null
    };
    const { data } = await http.post('/api/exam-sessions', normalizedPayload, { skipAutoToast: true });
    return data.data || data;
  },
  async updateExamSession(id, payload) {
    const normalizedPayload = {
      ...payload,
      scheduledDate: payload?.scheduledDate
        ? new Date(payload.scheduledDate).toISOString()
        : null
    };
    const { data } = await http.put(`/api/exam-sessions/${id}`, normalizedPayload, { skipAutoToast: true });
    return data.data || data;
  },
  async cancelExamSession(id, reason) {
    await http.post(`/api/exam-sessions/${id}/cancel`, null, {
      params: { reason }
    });
  },
  // REMOVIDO: closeExamSession - Fechamento automático
  // REMOVIDO: getActiveOnDemandSessions - Não há mais sessões públicas/sob demanda
  // REMOVIDO: assignUsersToSession - Sessões são individuais
  async getFutureSessions() {
    const { data } = await http.get('/api/exam-sessions/future');
    return data.data || data;
  },
  async getExamStatsByDate(startDate, endDate) {
    const { data } = await http.get('/api/exam-sessions/stats/by-date', {
      params: { startDate, endDate }
    });
    return data.data || data;
  },
  async getExamStatsByCertification() {
    const { data } = await http.get('/api/exam-sessions/stats/by-certification');
    return data.data || data;
  },
  // Exam lifecycle - Simulações e Exames Oficiais
  async startSimulator({ certificationId, count, duration }){
    const { data } = await http.post('/api/attempts/start', { 
      certificationId, 
      assignmentId: null, // null = simulação
      count, 
      durationMinutes: duration 
    }, { skipAutoToast: true }); // Desabilita toast automático - o componente trata erros especificamente
    // Normaliza resposta: backend retorna "attemptId", frontend espera "id"
    return { id: data.attemptId, ...data };
  },
  
  async getAttemptById(attemptId) {
    const { data } = await http.get(`/api/attempts/${attemptId}/detail`);
    return data.data || data;
  },

  async getAttemptDetail(attemptId) {
    const { data } = await http.get(`/api/attempts/${attemptId}/detail`);
    return data.data || data;
  },
  
  async getAttemptResult(attemptId) {
    const { data } = await http.get(`/api/attempts/${attemptId}/result`, {
      skipAutoToast: true
    });
    return data.data || data;
  },
  
  async submitAttempt({ attemptId, answers }) {
    const { data } = await http.post('/api/attempts/submit', { attemptId, answers }, { skipAutoToast: true });
    return data.data || data;
  },
  
  async saveQuestionAnswer(data) {
    const { attemptQuestionId, selectedOptionIds, flagged, timeSpent } = data;
    const response = await http.put(`/api/attempts/${data.attemptId}/answers`, {
      attemptQuestionId,
      selectedOptionIds,
      flagged,
      timeSpent
    }, { skipAutoToast: true });
    return response.data;
  },
  
  async expireAttempt(attemptId) {
    await http.post(`/api/attempts/${attemptId}/expire`, {}, { skipAutoToast: true });
  },
  
  async cancelAttempt(attemptId) {
    await http.delete(`/api/attempts/${attemptId}`);
  },
  
  async getUserAttempts(page = 0, size = 10) {
    const { data } = await http.get('/api/attempts/my', { params: { page, size } });
    return data.data || data;
  },
  
  async getUserSimulations(page = 0, size = 10) {
    const { data } = await http.get('/api/attempts/my/simulations', { params: { page, size } });
    return data.data || data;
  },
  
  async getSimulationStats() {
    const { data } = await http.get('/api/attempts/my/simulations/stats');
    return data.data || data;
  },
  
  async getUserOfficialAttempts(page = 0, size = 10) {
    const { data } = await http.get('/api/attempts/my/official', { params: { page, size } });
    return data.data || data;
  },
  
  async getUserAttemptsByCertification(certificationId, page = 0, size = 10) {
    const { data } = await http.get(`/api/attempts/my/certification/${certificationId}`, { params: { page, size } });
    return data.data || data;
  },
  
  async submitSimulator({ attemptId, answers }){
    const { data } = await http.post('/api/attempts/submit', { attemptId, answers });
    return data;
  },
  
  async startExam({ certificationId, count, durationMinutes, assignmentId }){
    try {
      const { data } = await http.post('/api/attempts/start', { 
        certificationId, 
        assignmentId, // não-null = exame oficial
        count, 
        durationMinutes 
      }); 
      return { id: data.attemptId, ...data };
    } catch(e){
      // surface backend error structure if available
      const resp = e?.response?.data;
      if(resp && resp.code){ throw Object.assign(new Error(resp.code), { apiError: resp }); }
      throw e;
    }
  },
  
  async submitExam({ attemptId, answers }){
    const { data } = await http.post('/api/attempts/submit', { attemptId, answers }, { skipAutoToast: true });
    return data.data || data;
  },
  
  async sendAttemptTelemetry(attemptId, payload) {
    if (!attemptId) return null;
    await http.post(`/api/attempts/telemetry/${attemptId}/events`, payload, { skipAutoToast: true });
    return null;
  },

  async expireExam(attemptId){ 
    const { data } = await http.post(`/api/attempts/${attemptId}/expire`, {}, { skipAutoToast: true });
    return data?.data || data || null;
  },
  
  async getAttempt(attemptId){ 
    try { 
      const { data } = await http.get(`/api/attempts/${attemptId}`); 
      return { id: data.attemptId || attemptId, ...data };
    } catch { 
      return null; 
    } 
  },
  
  async myExamAttempts({ page=0, size=10 } = {}){ 
    try { 
      const { data } = await http.get('/api/attempts/my', { params:{ page, size } }); 
      return data; 
    } catch { 
      return { items:[], page, size, total:0, totalPages:0 }; 
    } 
  },
  async applyForExam({ certificationId, applicationType }){ 
    try { 
      const { data } = await http.post('/api/exam-applications/apply', { 
        certificationId, 
        applicationType
      }); 
      return data; 
    } catch (error) { 
      console.error('Apply for exam error:', error);
      return { error: 'apply-failed' }; 
    } 
  },
  
  // Agenda um exame para uma aplicação aprovada
  async scheduleExam({ applicationId, scheduledDate, notes }) {
    try {
      const { data } = await http.post('/api/exam-applications/schedule', {
        applicationId,
        scheduledDate,
        notes
      }, {
        skipAutoToast: true // Evita toast automático do interceptor - tratamos manualmente
      });
      return data;
    } catch (error) {
      console.error('Schedule exam error:', error);
      throw error;
    }
  },
  
  // Busca candidaturas de exame com filtros (Admin)
  async searchExamApplications(searchRequest) {
    try {
      const { data } = await http.post('/api/exam-applications/search', searchRequest);
      return data;
    } catch (error) {
      console.error('Search exam applications error:', error);
      throw error;
    }
  },
  
  // Busca detalhes de uma candidatura específica
  async getExamApplicationById(applicationId) {
    try {
      const { data } = await http.get(`/api/exam-applications/${applicationId}`);
      return data;
    } catch (error) {
      console.error('Get exam application by ID error:', error);
      throw error;
    }
  },
  
  // Aprova uma candidatura de exame (Admin)
  async approveExamApplication(applicationId, comments) {
    try {
      const { data } = await http.post(`/api/exam-applications/${applicationId}/approve`, null, {
        params: { comments }
      });
      return data;
    } catch (error) {
      console.error('Approve exam application error:', error);
      throw error;
    }
  },
  
  // Rejeita uma candidatura de exame (Admin)
  async rejectExamApplication(applicationId, reason) {
    try {
      const { data } = await http.post(`/api/exam-applications/${applicationId}/reject`, null, {
        params: { reason }
      });
      return data;
    } catch (error) {
      console.error('Reject exam application error:', error);
      throw error;
    }
  },
  
  // Concede acesso após pagamento confirmado (Admin)
  async grantAccessExamApplication(applicationId, comments) {
    try {
      const { data } = await http.post(`/api/exam-applications/${applicationId}/grant-access`, null, {
        params: { comments }
      });
      return data;
    } catch (error) {
      console.error('Grant access exam application error:', error);
      throw error;
    }
  },

  // Busca candidaturas do usuário atual
  async getMyApplications() {
    try {
      const { data } = await http.get('/api/exam-applications/my');
      return data;
    } catch (error) {
      console.error('Get my applications error:', error);
      return [];
    }
  },
  
  async getMyExams(){ try { const { data } = await http.get('/api/assignments/my'); return { assignments:data, attempts:[] }; } catch { return { assignments:[], attempts:[] }; } },
  async adminListUsers(){ try { const { data } = await http.get('/api/admin/users'); return data.data || data; } catch { return []; } },
  async adminLockUser(id, locked){ const { data } = await http.patch(`/api/admin/users/${id}/lock`, { locked }); return data.data || data; },
  async adminCreateAdmin(payload){ const { data } = await http.post('/api/admin/users/create-admin', payload, { skipAutoToast: true }); return data.data || data; },
  async adminUserStats(){ const { data } = await http.get('/api/admin/users/stats'); return data.data || data; },
  async adminDeleteUser(userId){ const { data } = await http.delete(`/api/admin/users/${userId}`); return data.data || data; },
  async adminGetUser(userId){ const { data } = await http.get(`/api/admin/users/${userId}`); return data.data || data; },
  async adminGetUserProfile(userId){ const { data } = await http.get(`/api/admin/users/${userId}/profile`); return data.data || data; },
  async adminGetUserApplications(userId, params = {}){ const { page = 0, size = 10 } = params; const { data } = await http.get(`/api/exam-applications/user/${userId}`, { params:{ page, size } }); return data.data || data; },
  async adminSearchAttempts(payload){ const { data } = await http.post('/api/attempts/search', payload); return data.data || data; },
  async adminGetUserCPDSummary(userId){ const { data } = await http.get(`/api/admin/users/${userId}/cpd/summary`); return data.data || data; },
  async adminGetUserCPDActivities(userId, params = {}){ const { page = 0, size = 5 } = params; const { data } = await http.get(`/api/admin/users/${userId}/cpd/activities`, { params:{ page, size } }); return data.data || data; },
  async adminGetUserCPDCycles(userId, params = {}){ const { page = 0, size = 5 } = params; const { data } = await http.get(`/api/admin/users/${userId}/cpd/cycles`, { params:{ page, size } }); return data.data || data; },
  async adminGetUserActiveCPDCycle(userId){ const { data } = await http.get(`/api/admin/users/${userId}/cpd/cycles/active`); return data.data || data; },
  async getMaterials(certId){ try { const { data } = await http.get('/api/materials/by-cert/'+certId); return data; } catch { return []; } },
  async verifyCertificate(serial){ return this.verifyCertificateReal(serial); },
  async requestEmailVerification(email){ const { data } = await http.post('/api/auth/request-email-verification?email='+encodeURIComponent(email), {}, { skipAutoToast: true }); return data; },
  async verifyEmail(token){ const { data } = await http.post('/api/auth/verify-email', { token }, { skipAutoToast: true }); return data; },
  async forgotPassword(email){ const { data } = await http.post('/api/auth/forgot-password', { email }); return data; },
  async resetPassword(token,newPassword){ const { data } = await http.post('/api/auth/reset-password', { token, newPassword }); return data; },
  // Admin - Questions
  async adminListQuestions(params = {}) {
    const {
      page = 0,
      size = 25,
      sort = 'content',
      direction = 'asc'
    } = params;
    const query = { page, size, sort, direction };
    const { data } = await http.get('/api/questions', { params: query });
    return data.data || data;
  },
  async adminSearchQuestions(payload) {
    const { data } = await http.post('/api/questions/search', payload);
    return data.data || data;
  },
  async adminGetQuestion(id) {
    const { data } = await http.get(`/api/questions/${id}`);
    return data.data || data;
  },
  async adminCreateQuestion(payload) {
    const { data } = await http.post('/api/questions', payload, { skipAutoToast: true });
    return data.data || data;
  },
  async adminUpdateQuestion(id, payload) {
    const { data } = await http.put(`/api/questions/${id}`, payload, { skipAutoToast: true });
    return data.data || data;
  },
  async adminDeactivateQuestion(id) {
    await http.delete(`/api/questions/${id}`);
  },
  async adminDeactivateQuestionsBulk(payload) {
    await http.post('/api/questions/deactivate-batch', payload);
  },
  async adminQuestionOverviewStats(payload = {}) {
    const { data } = await http.post('/api/questions/stats/overview', payload);
    return data.data || data;
  },
  async adminQuestionStatsByDomain(certificationId) {
    const { data } = await http.get(`/api/questions/stats/domain/${certificationId}`);
    return data.data || data;
  },
  async adminQuestionStatsByDifficulty(certificationId) {
    const { data } = await http.get(`/api/questions/stats/difficulty/${certificationId}`);
    return data.data || data;
  },
  async adminListAttempts(params){ const { data } = await http.get('/api/admin/attempts', { params }); return data.data || data; },
  async adminAttemptDetail(id){ const { data } = await http.get('/api/admin/attempts/'+id); return data.data || data; },
  async adminForceFinishAttempt(id){ const { data } = await http.post('/api/admin/attempts/'+id+'/force-finish'); return data.data || data; },
  async adminForceExpireAttempt(id){ const { data } = await http.post('/api/admin/attempts/'+id+'/expire'); return data.data || data; },
  async adminAttemptStats(params={}){ const { certificationId, userId } = params; const { data } = await http.get('/api/admin/attempts/stats', { params:{ certificationId, userId } }); return data.data || data; },
  
  // Admin: create certification (backend preferred)
  async createCertification(payload){
    const { data } = await http.post('/api/admin/certifications', payload, { skipAutoToast: true });
    return data.data || data;
  },
  async updateCertification(id,payload){
    const { data } = await http.put('/api/admin/certifications/'+id, payload, { skipAutoToast: true });
    return data.data || data;
  },
  async adminDeleteCertification(id){ const { data } = await http.delete('/api/admin/certifications/'+id); return data.data || data; },
  async adminListCertifications(params = {}) {
    const {
      page = 0,
      size = 25,
      search,
      active,
      level,
      sort = 'createdAt,desc'
    } = params;
    const query = { page, size, sort };
    if (search) query.search = search;
    if (typeof active === 'boolean') query.active = active;
    if (level) query.level = level;
    const { data } = await http.get('/api/admin/certifications', { params: query });
    return data.data || data;
  },
  async adminCertificationStats() {
    const { data } = await http.get('/api/admin/certifications/stats');
    return data.data || data;
  },
  async adminGetCertification(id){ const { data } = await http.get('/api/admin/certifications/'+id); return data.data || data; },
  async adminUpdateCertificationSettings(id, payload){ const { data } = await http.patch('/api/admin/certifications/'+id+'/settings', payload); return data.data || data; },
  async myCertificates(){ try { const { data } = await http.get('/api/certificates/mine'); return data; } catch { return []; } }
  ,async verifyCertificateReal(serial){ try { const { data } = await http.get('/api/certificates/verify/'+serial); return data; } catch { return { valid:false }; } }
  ,async getMyAssignmentsPaged({ page=0, size=20 }={}){ try { const { data } = await http.get('/api/assignments/my/paged', { params:{ page, size } }); return data; } catch { return { items:[], page, size, total:0, totalPages:0 }; } }
  ,async adminDashboardSummary(){ const { data } = await http.get('/api/admin/dashboard/summary'); return data.data || data; },
  async adminAuditList(params){ const { data } = await http.get('/api/admin/audit', { params }); return data.data || data; },
  async adminAuditStats(params){ const { data } = await http.get('/api/admin/audit/stats', { params }); return data.data || data; },
  async adminAttemptsEngagement(params={}){ const { from, to } = params; const { data } = await http.get('/api/admin/attempts/engagement', { params:{ from, to } }); return data.data || data; },
  async adminUsersPaged(params){ const { data } = await http.get('/api/admin/users/paged', { params }); return data.data || data; },
  async adminUsersExport(params){ const blob = await http.get('/api/admin/users/export', { params, responseType:'blob' }); return blob.data; },
  async adminAnalyticsTrend30d(){ const { data } = await http.get('/api/admin/analytics/attempts/trend30d'); return data.data || data; },
  async adminAnalyticsDistribution(params={}){ const { certificationId, sample } = params; const { data } = await http.get('/api/admin/analytics/distribution', { params:{ certificationId, sample } }); return data.data || data; },
  async adminAnalyticsPassRate(params={}){ const { sort='passRate', dir='desc', codeFilter } = params; const { data } = await http.get('/api/admin/analytics/pass-rate', { params:{ sort, dir, codeFilter } }); return data.data || data; },
  async adminAnalyticsPassRateExport(params={}){ const { sort='passRate', dir='desc', codeFilter } = params; const resp = await http.get('/api/admin/analytics/pass-rate/export', { params:{ sort, dir, codeFilter }, responseType:'blob' }); return resp.data; },
  async adminRevokeCertificate(id, reason){
    const { data } = await http.post(`/api/admin/certificates/${id}/revoke`, { revocationReason: reason }, { skipAutoToast: true });
    return data.data || data;
  },
  async adminRegenerateCertificate(id){
    const { data } = await http.post(`/api/admin/certificates/${id}/regenerate`, null, { skipAutoToast: true });
    return data.data || data;
  },
  async adminListCertificates(params={}){
    const {
      page = 0,
      size = 20,
      sort = 'issueDate',
      direction = 'desc'
    } = params;

    const { data } = await http.get('/api/admin/certificates', {
      params: { page, size, sort, direction }
    });
    return data.data || data;
  },
  async adminListCertificatesByCertification(certificationId, params={}){
    const {
      page = 0,
      size = 20,
      sort = 'issueDate',
      direction = 'desc'
    } = params;

    const { data } = await http.get(`/api/admin/certifications/${certificationId}/certificates`, {
      params: { page, size, sort, direction }
    });
    return data.data || data;
  },
  async adminGetCertificateStats(filter={}){
    const { data } = await http.post('/api/admin/dashboard/stats/certificates', filter || {});
    return data.data || data;
  },
  async adminGetCertificateTemplates(certificationId){
    const endpoint = certificationId
      ? `/api/admin/certificate-templates/certification/${certificationId}`
      : '/api/admin/certificate-templates';
    const { data } = await http.get(endpoint);
    return data.data || data;
  },
  async adminGetCertificateTemplate(id){
    const { data } = await http.get(`/api/admin/certificate-templates/${id}`);
    return data.data || data;
  },
  async adminCreateCertificateTemplate(payload){
    const { data } = await http.post('/api/admin/certificate-templates', payload, { skipAutoToast: true });
    return data.data || data;
  },
  async adminUpdateCertificateTemplate(id, payload){
    const { data } = await http.put(`/api/admin/certificate-templates/${id}`, payload, { skipAutoToast: true });
    return data.data || data;
  },
  async adminUploadCertificateTemplateFile(id, file){
    const formData = new FormData();
    formData.append('file', file);
    const { data } = await http.post(`/api/admin/certificate-templates/${id}/upload`, formData, {
      headers: { 'Content-Type': 'multipart/form-data' },
      skipAutoToast: true
    });
    return data.data || data;
  },
  async adminSetCertificateTemplateActive(id, active){
    const { data } = await http.patch(`/api/admin/certificate-templates/${id}/active`, null, {
      params: { active },
      skipAutoToast: true
    });
    return data.data || data;
  },
  async adminDeleteCertificateTemplate(id){
    await http.delete(`/api/admin/certificate-templates/${id}`);
  },
  
  // User Profile Academia Ilungi
  async getUserProfile(){ try { const { data } = await http.get('/api/users/me/profile'); return data; } catch { return null; } },
  async updateUserProfile(profileData){ try { const { data } = await http.put('/api/users/me/profile', profileData); return data; } catch(e) { throw new Error('profile-update-failed'); } },
  async uploadAvatar(formData){ try { const { data } = await http.post('/api/users/me/avatar', formData, { headers: { 'Content-Type': 'multipart/form-data' } }); return data; } catch(e) { throw new Error('avatar-upload-failed'); } },
  async removeAvatar(){ try { const { data } = await http.delete('/api/users/me/avatar'); return data; } catch(e) { throw new Error('avatar-remove-failed'); } },
  
  // User Dashboard
  async getDashboardOverview(){ try { const { data } = await http.get('/api/dashboard/overview'); return data; } catch { return null; } },
  async getDashboardStats(){ try { const { data } = await http.get('/api/dashboard/stats'); return data; } catch { return null; } },
  async getDashboardCertificationsProgress(limit = 5){ try { const { data } = await http.get('/api/dashboard/certifications-progress', { params: { limit } }); return data; } catch { return null; } },
  async getDashboardRecentActivities(limit = 10){ try { const { data } = await http.get('/api/dashboard/recent-activities', { params: { limit } }); return data; } catch { return null; } },
  async getDashboardInsights(){
    try {
      const { data } = await http.get('/api/dashboard/insights');
      return data;
    } catch {
      return null;
    }
  },
  async getDashboardUpcoming(limit = 5){ try { const { data } = await http.get('/api/dashboard/upcoming', { params: { limit } }); return data; } catch { return null; } },
  
  // Exam Applications
  async searchExamApplications(searchRequest) {
    const { data } = await http.post('/api/exam-applications/search', searchRequest);
    return data;
  },
  
  async getExamApplicationById(id) {
    const { data } = await http.get(`/api/exam-applications/${id}`);
    return data;
  },
  
  async approveExamApplication(id, comments = '') {
    const { data } = await http.post(`/api/exam-applications/${id}/approve`, null, {
      params: { comments }
    });
    return data;
  },
  
  async rejectExamApplication(id, reason) {
    const { data } = await http.post(`/api/exam-applications/${id}/reject`, null, {
      params: { reason }
    });
    return data;
  },
  
  async grantAccessExamApplication(id, comments = '') {
    const { data } = await http.post(`/api/exam-applications/${id}/grant-access`, null, {
      params: { comments }
    });
    return data;
  },
  
  // User Certification & Exam Management Endpoints
  async getUserCertificationsInProgress() {
    const { data } = await http.get('/api/user/certifications/in-progress');
    return data;
  },
  
  // Certificates
  async getUserCertificates(userId, params = {}) {
    const { page = 0, size = 20, sort = 'issueDate', direction = 'desc', status } = params;
    const queryParams = { page, size, sort, direction };
    if (status && status !== 'all') {
      queryParams.status = status;
    }
    const { data } = await http.get(`/api/users/${userId}/certificates`, {
      params: queryParams
    });
    return data;
  },
  
  async getUserCertificateStats(userId) {
    const { data } = await http.get(`/api/users/${userId}/certificates/stats`);
    return data;
  },
  
  async getCertificateById(certificateId) {
    const { data } = await http.get(`/api/certificates/${certificateId}`);
    return data;
  },
  
  async generateCertificatePdf(certificateId) {
    const { data } = await http.get(`/api/certificates/${certificateId}/pdf`);
    return data; // Returns PDF URL
  },
  
  async verifyCertificate(code) {
    const { data } = await http.post('/api/public/certificates/verify', { code });
    return data;
  },
  
  // Materials
  async getMaterialsByCertification(certificationId) {
    const { data } = await http.get(`/api/materials/certification/${certificationId}`);
    return data;
  },
  
  async getMaterialsByCertificationAndType(certificationId, materialType) {
    const { data } = await http.get(`/api/materials/certification/${certificationId}/type/${materialType}`);
    return data;
  },
  
  async getMaterialsByCertificationAndModule(certificationId, module) {
    const { data } = await http.get(`/api/materials/certification/${certificationId}/module/${module}`);
    return data;
  },
  
  async getMaterialById(materialId) {
    const { data } = await http.get(`/api/materials/${materialId}`);
    return data;
  },
  
  async searchMaterials(query, page = 0, size = 20) {
    const { data } = await http.get('/api/materials/search', {
      params: { query, page, size }
    });
    return data;
  },
  
  async getPublicMaterials() {
    const { data } = await http.get('/api/materials/public');
    return data;
  },
  
  async updateMaterialProgress(userId, progressData) {
    const { data } = await http.post('/api/materials/progress', progressData);
    return data;
  },
  
  async getUserMaterialProgress(materialId) {
    const { data } = await http.get(`/api/materials/progress/${materialId}`);
    return data;
  },
  
  async getUserMaterialProgressList(page = 0, size = 20) {
    const { data } = await http.get('/api/materials/progress', {
      params: { page, size }
    });
    return data;
  },
  
  async getUserMaterialProgressByCertification(certificationId, page = 0, size = 20) {
    const { data } = await http.get(`/api/materials/progress/certification/${certificationId}`, {
      params: { page, size }
    });
    return data;
  },
  
  async getUserExamAttempts(page = 0, size = 10) {
    const { data } = await http.get('/api/user/exam-attempts', {
      params: { page, size }
    });
    return data;
  },
  
  async getUserScheduledExams() {
    const { data } = await http.get('/api/user/exams/scheduled');
    return data;
  },
  
  async getUserApplicationsReadyToSchedule() {
    const { data } = await http.get('/api/user/exams/ready-to-schedule');
    return data;
  },

  // E-Learning Learner API methods
  async listLearnerCourses() {
    const { data } = await http.get('/api/elearning/courses');
    return data;
  },

  async getLearnerCourseDetail(courseId) {
    const { data } = await http.get(`/api/elearning/courses/${courseId}`);
    return data;
  },

  async getLearnerCourseProgress(courseId) {
    const { data } = await http.get(`/api/elearning/courses/${courseId}/progress`);
    return data;
  },

  async updateLessonProgress(progressData) {
    const { data } = await http.post('/api/elearning/lessons/progress', progressData);
    return data;
  },

  async updateLessonNote(noteData) {
    const { data } = await http.post('/api/elearning/lessons/notes', noteData);
    return data;
  },

  async deleteLessonNote(noteId) {
    await http.delete(`/api/elearning/lessons/notes/${noteId}`);
  },

  // Admin E-Learning API methods
  async adminListElearningCourses(params = {}) {
    const { search, certificationId, status, page = 0, size = 20, sort } = params;
    const { data } = await http.get('/api/admin/elearning/courses', {
      params: { search, certificationId, status, page, size, sort }
    });
    return data;
  },

  async adminGetElearningCourseStats() {
    const { data } = await http.get('/api/admin/elearning/courses/stats');
    return data;
  },

  async adminCreateElearningCourse(courseData) {
    const { data } = await http.post('/api/admin/elearning/courses', courseData);
    return data;
  },

  async adminGetElearningCourse(courseId) {
    const { data } = await http.get(`/api/admin/elearning/courses/${courseId}`);
    return data;
  },

  async adminUpdateElearningCourse(courseId, courseData) {
    const { data } = await http.put(`/api/admin/elearning/courses/${courseId}`, courseData);
    return data;
  },

  async adminPublishElearningCourse(courseId) {
    const { data } = await http.post(`/api/admin/elearning/courses/${courseId}/publish`);
    return data;
  },

  async adminUnpublishElearningCourse(courseId) {
    const { data } = await http.post(`/api/admin/elearning/courses/${courseId}/unpublish`);
    return data;
  },

  async adminArchiveElearningCourse(courseId) {
    const { data } = await http.post(`/api/admin/elearning/courses/${courseId}/archive`);
    return data;
  },

  async adminDeleteElearningCourse(courseId) {
    await http.delete(`/api/admin/elearning/courses/${courseId}`);
  },

  // Module Management
  async adminCreateElearningModule(courseId, moduleData) {
    const { data } = await http.post(`/api/admin/elearning/courses/${courseId}/modules`, moduleData);
    return data;
  },

  async adminUpdateElearningModule(courseId, moduleId, moduleData) {
    const { data } = await http.put(`/api/admin/elearning/courses/${courseId}/modules/${moduleId}`, moduleData);
    return data;
  },

  async adminDeleteElearningModule(courseId, moduleId) {
    await http.delete(`/api/admin/elearning/courses/${courseId}/modules/${moduleId}`);
  },

  async adminReorderElearningModules(courseId, moduleIds) {
    const { data } = await http.post(`/api/admin/elearning/courses/${courseId}/modules/reorder`, moduleIds);
    return data;
  },

  // Lesson Management
  async adminCreateElearningLesson(courseId, moduleId, lessonData) {
    const { data } = await http.post(`/api/admin/elearning/courses/${courseId}/modules/${moduleId}/lessons`, lessonData);
    return data;
  },

  async adminUpdateElearningLesson(courseId, moduleId, lessonId, lessonData) {
    const { data } = await http.put(`/api/admin/elearning/courses/${courseId}/modules/${moduleId}/lessons/${lessonId}`, lessonData);
    return data;
  },

  async adminDeleteElearningLesson(courseId, moduleId, lessonId) {
    await http.delete(`/api/admin/elearning/courses/${courseId}/modules/${moduleId}/lessons/${lessonId}`);
  },

  async adminReorderElearningLessons(courseId, moduleId, lessonIds) {
    const { data } = await http.post(`/api/admin/elearning/courses/${courseId}/modules/${moduleId}/lessons/reorder`, lessonIds);
    return data;
  },

  // Upload
  async adminUploadElearningLessonVideo(video, thumbnail, durationSeconds, lessonId, onProgress) {
    const formData = new FormData();
    formData.append('video', video);
    formData.append('thumbnail', thumbnail);
    formData.append('durationSeconds', durationSeconds);
    if (lessonId !== undefined && lessonId !== null && lessonId !== '') {
      formData.append('lessonId', lessonId);
    }
    
    // DO NOT set Content-Type header for FormData - axios handles it automatically
    const config = {};
    if (onProgress) {
      config.onUploadProgress = (progressEvent) => {
        const percentCompleted = Math.round((progressEvent.loaded * 100) / progressEvent.total);
        onProgress(percentCompleted, progressEvent.loaded, progressEvent.total);
      };
    }
    
    const { data } = await http.post('/api/admin/elearning/lessons/upload', formData, config);
    return data;
  },

  async adminUploadElearningLessonDocument(file, lessonId, onProgress) {
    const formData = new FormData();
    formData.append('file', file);
    if (lessonId !== undefined && lessonId !== null && lessonId !== '') {
      formData.append('lessonId', lessonId);
    }
    
    const config = {};
    if (onProgress) {
      config.onUploadProgress = (progressEvent) => {
        const percentCompleted = Math.round((progressEvent.loaded * 100) / progressEvent.total);
        onProgress(percentCompleted, progressEvent.loaded, progressEvent.total);
      };
    }
    
    const { data } = await http.post('/api/admin/elearning/lessons/upload-document', formData, config);
    return data;
  },

  async adminUploadElearningLessonImage(file, lessonId, onProgress) {
    const formData = new FormData();
    formData.append('file', file);
    if (lessonId !== undefined && lessonId !== null && lessonId !== '') {
      formData.append('lessonId', lessonId);
    }
    
    const config = {};
    if (onProgress) {
      config.onUploadProgress = (progressEvent) => {
        const percentCompleted = Math.round((progressEvent.loaded * 100) / progressEvent.total);
        onProgress(percentCompleted, progressEvent.loaded, progressEvent.total);
      };
    }
    
    const { data } = await http.post('/api/admin/elearning/lessons/upload-image', formData, config);
    return data;
  },

  // Generic file upload wrapper for lesson content (delegates to specific handlers)
  async adminUploadElearningLessonFile(file, fileType = 'DOCUMENT') {
    if (!file) {
      throw new Error('File is required');
    }

    switch (fileType) {
      case 'VIDEO': {
        // Extract video metadata (duration, thumbnail) from frontend
        // This would typically be done in the component using Canvas API
        // For now, we delegate to a method that expects pre-processed data
        // The component should provide durationSeconds and thumbnail
        // This is a simplified wrapper - actual implementation in component
        const formData = new FormData();
        formData.append('video', file);
        formData.append('thumbnail', file); // Placeholder - component should provide actual thumbnail
        formData.append('durationSeconds', 0); // Placeholder - component should extract this
        
        try {
          const { data } = await http.post('/api/admin/elearning/lessons/upload', formData);
          return {
            url: data.contentUrl || data.videoUrl,
            fileUrl: data.contentUrl || data.videoUrl,
            type: 'VIDEO'
          };
        } catch (error) {
          console.error('Video upload failed:', error);
          throw error;
        }
      }
      
      case 'DOCUMENT': {
        return await this.adminUploadElearningLessonDocument(file);
      }
      
      case 'IMAGE': {
        return await this.adminUploadElearningLessonImage(file);
      }
      
      default: {
        throw new Error(`File type '${fileType}' is not supported`);
      }
    }
  },

  // Partners endpoints
  async adminListPartners() {
    const { data } = await http.get('/api/admin/partners/applications');
    return (data.data || data) || [];
  },

  async adminGetPartner(id) {
    const { data } = await http.get('/api/admin/partners/applications/' + id);
    return data.data || data;
  },

  async adminTelemetryActiveAttempts() {
    const { data } = await http.get('/api/attempts/telemetry/active');
    return data;
  },

  async adminTelemetrySnapshot(attemptId) {
    const { data } = await http.get(`/api/attempts/telemetry/${attemptId}/snapshot`);
    return data;
  },

  async adminTelemetryTimeline(attemptId, page = 0, size = 50) {
    const { data } = await http.get(`/api/attempts/telemetry/${attemptId}/timeline`, {
      params: { page, size }
    });
    return data;
  },

  async adminTelemetryHistory({ page = 0, size = 20, search, status } = {}) {
    const params = { page, size };
    if (search) params.search = search;
    if (Array.isArray(status) && status.length) {
      params.status = status.join(',');
    } else if (typeof status === 'string' && status.trim().length) {
      params.status = status;
    }
    const { data } = await http.get('/api/attempts/telemetry/history', { params });
    return data;
  },

  async adminTelemetryDetail(attemptId) {
    const { data } = await http.get(`/api/attempts/telemetry/${attemptId}/detail`);
    return data;
  },

  // ===================== Insights Hub (Public) =====================

  async getInsights(params = {}) {
    const { data } = await http.get('/api/insights', { params });
    return data;
  },

  async getInsightBySlug(slug) {
    const { data } = await http.get(`/api/insights/${slug}`);
    return data;
  },

  async getInsightTags() {
    const { data } = await http.get('/api/insights/tags');
    return data;
  },

  async subscribeNewsletter(email) {
    const { data } = await http.post('/api/newsletter/subscribe', { email });
    return data;
  },

  // ===================== Insights Hub (Admin) =====================

  async adminListInsights(params = {}) {
    const { data } = await http.get('/api/admin/insights', { params });
    return data;
  },

  async adminGetInsight(id) {
    const { data } = await http.get(`/api/admin/insights/${id}`);
    return data;
  },

  async adminCreateInsight(payload) {
    const { data } = await http.post('/api/admin/insights', payload);
    return data;
  },

  async adminUpdateInsight(id, payload) {
    const { data } = await http.put(`/api/admin/insights/${id}`, payload);
    return data;
  },

  async adminDeleteInsight(id) {
    const { data } = await http.delete(`/api/admin/insights/${id}`);
    return data;
  },

  async adminUpdateInsightStatus(id, status) {
    const { data } = await http.patch(`/api/admin/insights/${id}/status`, { status });
    return data;
  },

  async adminUpdateInsightFeatured(id, featured) {
    const { data } = await http.patch(`/api/admin/insights/${id}/featured`, { featured });
    return data;
  },

  async adminGetInsightStats() {
    const { data } = await http.get('/api/admin/insights/stats');
    return data;
  },

  async adminUploadInsightImage(file) {
    const formData = new FormData();
    formData.append('file', file);
    const { data } = await http.post('/api/admin/insights/upload-image', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    });
    return data;
  },

  async adminUploadInsightDocument(file) {
    const formData = new FormData();
    formData.append('file', file);
    const { data } = await http.post('/api/admin/insights/upload-document', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    });
    return data;
  },

  async adminUploadAuthorAvatar(file) {
    const formData = new FormData();
    formData.append('file', file);
    const { data } = await http.post('/api/admin/insights/upload-avatar', formData, {
      headers: { 'Content-Type': 'multipart/form-data' }
    });
    return data;
  },

  // ===================== Authors (Admin) =====================

  async adminListAuthors(params = {}) {
    const { data } = await http.get('/api/admin/authors/paged', { params });
    return data;
  },

  async adminListAllAuthors() {
    const { data } = await http.get('/api/admin/authors');
    return data;
  },

  async adminGetAuthor(id) {
    const { data } = await http.get(`/api/admin/authors/${id}`);
    return data;
  },

  async adminCreateAuthor(payload) {
    const { data } = await http.post('/api/admin/authors', payload);
    return data;
  },

  async adminUpdateAuthor(id, payload) {
    const { data } = await http.put(`/api/admin/authors/${id}`, payload);
    return data;
  },

  async adminDeleteAuthor(id) {
    const { data } = await http.delete(`/api/admin/authors/${id}`);
    return data;
  },

  // ===================== Newsletter (Admin) =====================

  async adminListNewsletterSubscribers(params = {}) {
    const { data } = await http.get('/api/admin/newsletter/subscribers', { params });
    return data;
  },

  async adminExportNewsletterSubscribers() {
    const { data } = await http.get('/api/admin/newsletter/subscribers/export', {
      responseType: 'blob'
    });
    return data;
  },

  async adminRemoveNewsletterSubscriber(id) {
    const { data } = await http.delete(`/api/admin/newsletter/subscribers/${id}`);
    return data;
  },

  // ===================== Membership =====================

  async getMembershipPlans() {
    const { data } = await http.get('/api/membership/plans');
    return data;
  },

  async getMyMembership() {
    const { data } = await http.get('/api/membership/me');
    return data;
  },

  async requestMembership(payload) {
    const { data } = await http.post('/api/membership/request', payload);
    return data;
  },

  async cancelMembershipRequest() {
    const { data } = await http.post('/api/membership/cancel');
    return data;
  },

  // Membership Admin
  async adminGetMemberships(params = {}) {
    const { data } = await http.get('/api/admin/memberships', { params });
    return data;
  },

  async adminGetMembership(id) {
    const { data } = await http.get(`/api/admin/memberships/${id}`);
    return data;
  },

  async adminProcessMembershipAction(id, payload) {
    const { data } = await http.post(`/api/admin/memberships/${id}/action`, payload);
    return data;
  },

  async adminGetMembershipStats() {
    const { data } = await http.get('/api/admin/memberships/stats');
    return data;
  }
};

