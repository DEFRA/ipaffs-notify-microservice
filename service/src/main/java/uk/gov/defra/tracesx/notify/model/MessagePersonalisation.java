package uk.gov.defra.tracesx.notify.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@Builder
@AllArgsConstructor
public class MessagePersonalisation {

  private final String referenceNumber;
  private final String bcpName;
  private final String notificationsUrl;
  // Fills "((documentTypeText))" in templates shared between CHED types, such as "plant" or
  // "animal". Left out of the request when the queue message has none.
  @JsonInclude(JsonInclude.Include.NON_NULL)
  private final String documentTypeText;
}
