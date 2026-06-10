

import com.warehouse.model.*;
import com.warehouse.repositoty.AssemblyTaskRepository;
import com.warehouse.repositoty.AssemblyTaskRepositoryImpl;
import com.warehouse.repositoty.UserRepository;
import com.warehouse.repositoty.UserRepositoryImpl;
import com.warehouse.service.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // --- 1. ПІДГОТОВКА СЕРЕДОВИЩА (Імітація бази даних) ---
        UserRepository userRepository = new UserRepositoryImpl();
        AssemblyTaskRepository taskRepository = new AssemblyTaskRepositoryImpl();

        // Створюємо працівника і кладемо в репозиторій
        User worker = new User("Serhii", "login_wh", "1234");
        userRepository.save(worker);

        // Створюємо товар та рядок завдання (TaskItem)
        Product productA = new Product("A-100");
        TaskItem item1 = new TaskItem(productA, 5, "Zone_A");

        List<TaskItem> items = new ArrayList<>();
        items.add(item1);

        // Створюємо саму зборку для Сектора 1 і кладемо в репозиторій
        AssemblyTask task1 = new AssemblyTask(items, 1, LocalDateTime.now(), "Route_1", 1);
        taskRepository.save(task1);

        // --- 2. ЗАПУСК БЕКЕНДУ ---
        AuthService authService = new AuthService(userRepository);
        TaskService taskService = new TaskService(taskRepository);


        // --- 3. САМ ТЕСТ (Імітуємо дії на сканері) ---
        System.out.println("=== СТАРТ ЗМІНИ ===");

        // Крок 1: Логін
        boolean isLogged = authService.authenticate("login_wh", "1234");
        System.out.println("1. Авторизація пройшла: " + isLogged);

        if (isLogged) {
            // Крок 2: Працівник вибирає Сектор 1 і натискає "Почати"
            AssemblyTask myTask = taskService.startCollection(1, worker);
            System.out.println("2. Отримано зборку зі статусом: " + myTask.getStatus().name());
            System.out.println("   Зборку виконує: " + myTask.getUser().getName());

            // Крок 3: Працівник сканує ящик
            boolean boxConnected = taskService.connectToBox(myTask, "BOX-777");
            System.out.println("3. Ящик підв'язано: " + boxConnected);

            // Крок 4: На екрані з'явився товар. Працівник йде до нього і пікає штрихкод "A-100" та вводить кількість 5
            TaskItem currentItem = myTask.getItems().get(0); // Беремо перший товар зі списку


            System.out.println("\n----------------------------");
            boolean collectionHasBrak = taskService.authorizeShortage(currentItem,3,"SUPER-123");
            System.out.println("Brak status:" +  collectionHasBrak
                    + "\nCollection stop-reason:" + currentItem.getReason());
            System.out.println("----------------------------\n");


            // Крок 5: Перевіряємо, чи можна закривати зборку
            boolean isFinished = taskService.isTaskFinished(myTask);
            System.out.println("5. Зборка повністю завершена: " + isFinished);
        }
    }
}