import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Invoker {

    public static void invokeMethods() throws Exception {

        MyClass obj = new MyClass();
        Method[] methods = MyClass.class.getDeclaredMethods();

        for (Method method : methods) {

            if (method.isAnnotationPresent(Repeat.class)) {

                int modifiers = method.getModifiers();

                if (Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers)) {

                    Repeat repeat = method.getAnnotation(Repeat.class);
                    method.setAccessible(true);

                    Object[] arguments = new Object[method.getParameterCount()];
                    Class<?>[] types = method.getParameterTypes();

                    for (int i = 0; i < types.length; i++) {
                        if (types[i] == String.class) {
                            arguments[i] = "Тест";
                        } else if (types[i] == int.class) {
                            arguments[i] = 10 + i;
                        } else if (types[i] == double.class) {
                            arguments[i] = 1.5;
                        } else if (types[i] == boolean.class) {
                            arguments[i] = true;
                        }
                    }

                    for (int i = 0; i < repeat.times(); i++) {
                        method.invoke(obj, arguments);
                    }
                }
            }
        }
    }
}
