package com.example.portal.membership;

/**
 * Status possíveis para um membership
 */
public enum MembershipStatus {
    PENDING,    // Aguardando pagamento e aprovação do admin
    ACTIVE,     // Membership ativo (pagamento confirmado e aprovado pelo admin)
    EXPIRED,    // Membership expirado (passou 1 ano sem renovação)
    CANCELLED,  // Membership cancelado pelo usuário ou admin
    REJECTED    // Membership rejeitado pelo admin
}
