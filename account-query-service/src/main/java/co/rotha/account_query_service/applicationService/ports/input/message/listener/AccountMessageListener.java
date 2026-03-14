package co.rotha.account_query_service.applicationService.ports.input.message.listener;


import co.istad.rotha.common.domain.event.AccountCreatedEvent;

public interface AccountMessageListener {
    void onAccountCreatedEvent(AccountCreatedEvent accountCreatedEvent);
}
