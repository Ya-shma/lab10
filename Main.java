import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        University uni = new University();

        Faculty faculty = new Faculty("Факультет компьютерных наук");
        Dean dean = new Dean(1234, "Иванов Иван Андреевич", "i1_ivanov@mail.ru");
        faculty.assignDean(dean);

        Institute institute = new Institute("Институт биоинформатики и биоинженерии", "ул. Университетская, 1");
        faculty.addInstitute(institute);

        uni.addFaculty(faculty);

        Lecturer lecturer = new Lecturer(5432, "Васильев Аркадий Петрович", "vass@mail.ru", "Биоинформатика");
        institute.addResearcher(lecturer);

        Course newCourse = new Course(221, "Биоинформатические алгоритмы", 16);
        Course course = new Course(12, "Методы машинного обучения", 10);

        lecturer.addCourse(newCourse);
        lecturer.addCourse(course);

        Project project = new Project("Bio analysis", LocalDate.of(2025, 3, 10), LocalDate.of(2025, 6, 10));
        lecturer.assignToProject(new Participation(project, 120));

        System.out.println(" Информация о сотрудниках:");
        System.out.println("Декан:" + dean.getContactInfo());
        System.out.println("Лектор:" + lecturer.getContactInfo());

        System.out.println("\nКурсы лектора:");
        lecturer.listCourses();

        System.out.println("\nПроекты лектора:");
        System.out.println("Общее количество часов по проектам: " + lecturer.getTotalProjectHours());

        System.out.println("\nУниверситет:");
        System.out.println("Количество факультетов: " + uni.countEmployees());
    }
}