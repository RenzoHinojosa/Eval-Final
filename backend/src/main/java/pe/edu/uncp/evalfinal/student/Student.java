package pe.edu.uncp.evalfinal.student;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="students", uniqueConstraints={@UniqueConstraint(name="uk_student_code",columnNames="student_code"),@UniqueConstraint(name="uk_student_dni",columnNames="dni"),@UniqueConstraint(name="uk_student_email",columnNames="email")})
public class Student {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
@NotBlank @Size(max=20) @Column(name="student_code",nullable=false,length=20) private String code;
@NotBlank @Pattern(regexp="\\d{8}",message="El DNI debe tener 8 dígitos") @Column(nullable=false,length=8) private String dni;
@NotBlank @Size(max=80) @Column(nullable=false,length=80) private String names;
@NotBlank @Size(max=100) @Column(nullable=false,length=100) private String surnames;
@NotBlank @Email @Size(max=120) @Column(nullable=false,length=120) private String email;
@NotBlank @Size(max=120) @Column(nullable=false,length=120) private String career;
protected Student() {} public Long getId(){return id;} public String getCode(){return code;} public void setCode(String v){code=clean(v);} public String getDni(){return dni;} public void setDni(String v){dni=clean(v);} public String getNames(){return names;} public void setNames(String v){names=clean(v);} public String getSurnames(){return surnames;} public void setSurnames(String v){surnames=clean(v);} public String getEmail(){return email;} public void setEmail(String v){email=v==null?null:v.trim().toLowerCase();} public String getCareer(){return career;} public void setCareer(String v){career=clean(v);} private String clean(String v){return v==null?null:v.trim();}
}