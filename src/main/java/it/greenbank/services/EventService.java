package it.greenbank.services;

import java.util.List;
import java.util.Objects;

import it.greenbank.entities.Event;
import it.greenbank.entities.EventType;
import it.greenbank.repository.EventRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;

@ApplicationScoped
public class EventService {

    @Inject
    public EventService(EventRepository eventRepository, UserService userService, AccountService accountService) {
        this.eventRepository = eventRepository;
        this.userService = userService;
        this.accountService = accountService;
    }

    EventRepository eventRepository;
    UserService userService;
    AccountService accountService;

    public List<Event> getEventsByType(EventType eventType) {
        return eventRepository.find("eventType = ?1", eventType).list();
    }

    @Transactional
    public void registerEvent(String eventType, Long userId, Long accountId) {
        Event event = new Event();

        if (Objects.nonNull(accountId)) {
            event.account = accountService.getAccount(accountId);
        }
        
        event.user = userService.getUser(userId);

        event.eventType = EventType.valueOf(eventType);

        eventRepository.persist(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.listAll();
    }

    public List<Event> getEventsForUserId(Long userId) {
        return eventRepository.list("user.idUser = ?1", userId);
    }

    public List<Event> getEventsForAccountId(Long accountId) {
        return eventRepository.list("account.idAccount = ?1", accountId);
    }

    @Transactional
    public void deleteAllEvents() {
        eventRepository.deleteAll();
    }
    
}
