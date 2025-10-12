package az.ingress.dao.entity;

import java.util.Set;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToOne;
import javax.validation.constraints.Email;
import javax.validation.constraints.Pattern;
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
public class Guide {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  String name;
  @Email
  String email;
  @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Telefon nomresi dogru formatda deyil")
  String phoneNumber;

  @ManyToMany
  @JoinTable(
      name = "tour_guide",
      joinColumns = @JoinColumn(name = "guide_id"),
      inverseJoinColumns = @JoinColumn(name = "tour_id")
  )
  Set<Tour> tours;

  @OneToOne
  @JoinColumn(name = "passport_id")
  Passport passport;
}
