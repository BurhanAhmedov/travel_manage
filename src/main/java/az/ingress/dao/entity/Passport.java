package az.ingress.dao.entity;

import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Passport {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  String passportNumber;

  Date issueDate;
  Date expiryDate;
  String country;

  @OneToOne(mappedBy = "passport")
  Guide guide;

}
