/**
 * Authentication utility functions
 */

/**
 * Check if a JWT token is expired
 * @param {string} token - JWT token
 * @returns {boolean} - true if token is expired or invalid
 */
export function isTokenExpired(token) {
  if (!token) return true;
  
  try {
    // Parse JWT payload (middle part after splitting by '.')
    const base64Url = token.split('.')[1];
    if (!base64Url) return true;
    
    const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');
    const jsonPayload = decodeURIComponent(
      atob(base64)
        .split('')
        .map(c => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2))
        .join('')
    );
    
    const payload = JSON.parse(jsonPayload);
    
    // Check if token has expiration time
    if (!payload.exp) return false; // No expiration means it doesn't expire
    
    // Check if current time is past expiration (com buffer de segurança de 30 segundos)
    const currentTime = Math.floor(Date.now() / 1000);
    const expirationTime = payload.exp;
    
    return currentTime >= (expirationTime - 30); // 30 second buffer
  } catch (error) {
    console.warn('Error parsing JWT token:', error);
    return true; // If we can't parse it, consider it expired
  }
}

/**
 * Get time until token expiration in seconds
 * @param {string} token - JWT token
 * @returns {number} - seconds until expiration, or 0 if expired/invalid
 */
export function getTokenExpirationTime(token) {
  if (!token) return 0;
  
  try {
    const base64Url = token.split('.')[1];
    if (!base64Url) return 0;
    
    const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/');
    const jsonPayload = decodeURIComponent(
      atob(base64)
        .split('')
        .map(c => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2))
        .join('')
    );
    
    const payload = JSON.parse(jsonPayload);
    
    if (!payload.exp) return Infinity; // No expiration
    
    const currentTime = Math.floor(Date.now() / 1000);
    const expirationTime = payload.exp;
    
    return Math.max(0, expirationTime - currentTime);
  } catch (error) {
    return 0;
  }
}