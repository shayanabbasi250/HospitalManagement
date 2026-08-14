
package HospitalManagement.model;
public abstract class Person {
  private String firstName;
  private String lastName;
  private String nationalCode;
  private int age;
  private String phoneNumber;
public Person(String firstName, String lastName, String nationalCode, int age, String phoneNumber){
    if(firstName == null || firstName.trim().isEmpty())
      throw new IllegalArgumentException("First Name is null or empty");
    if(lastName == null || lastName.trim().isEmpty())
      throw new IllegalArgumentException("Last Name is null or empty");
    if(nationalCode == null || !nationalCode.trim().matches("\\d{10}"))
      throw new IllegalArgumentException("National code must contain exactly 10 digits");
    if(age <= 0 || age > 120)
      throw new IllegalArgumentException("Age must be between 1 and 120");
    if(phoneNumber == null)
      throw new IllegalArgumentException("Phone number is null or empty");
    if(!phoneNumber.trim().matches("09\\d{9}")) //starts with 09 , all numbers , 9 digits after 09.
      throw new IllegalArgumentException("Phone number must contain 11 digits and starts with 09");
  this.firstName = firstName.trim();
  this.lastName = lastName.trim();
  this.nationalCode = nationalCode.trim();
  this.age = age;
  this.phoneNumber = phoneNumber.trim();
}
public String getFirstName(){
    return firstName;
}
void setFirstName(String firstName){
    if(firstName == null || firstName.trim().isEmpty())
      throw new IllegalArgumentException("First Name is null or empty");
    this.firstName = firstName.trim();
}
public String getLastName(){
    return lastName;
}
void setLastName(String lastName){
    if(lastName == null || lastName.trim().isEmpty())
      throw new IllegalArgumentException("Last Name is null or empty");
    this.lastName = lastName.trim();
}
public String getNationalCode(){
    return nationalCode;
}
void setNationalCode(String nationalCode){
    if(nationalCode == null || nationalCode.trim().isEmpty())
      throw new IllegalArgumentException("National code is null or empty");
    this.nationalCode = nationalCode.trim();
}
public int getAge(){
    return age;
}
void setAge(int age){
    if(age <= 0 || age > 120)
      throw new IllegalArgumentException("Age must be between 1 and 120");
    this.age = age;
}
public String getPhoneNumber(){
    return phoneNumber;
}
void setPhoneNumber(String phoneNumber){
    if(phoneNumber == null)
      throw new IllegalArgumentException("Phone number is null or empty");
    if(!phoneNumber.trim().matches("09\\d{9}")) 
      throw new IllegalArgumentException("Phone number must contain 11 digits and starts with 09");
    this.phoneNumber = phoneNumber.trim();
}
public String showInfo(){
    return "Firstname: " + firstName + "\nLastName: " + lastName + "\nAge: " + age + "\nNationalCode: " + nationalCode + "\nPhoneNumber: " + phoneNumber;
}
}
