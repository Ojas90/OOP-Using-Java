package programming_essentials;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import collection_framework.Department;

public class ReflectionExampleMain {
	private static void printStringClassInfo() {
		Class<String> stringClass = String.class;
		String className = stringClass.getName();
		System.out.println("Class Name: " + className);
		System.out.println("Printing method names: ");
		Method[] allMethods = stringClass.getDeclaredMethods();
		for(Method currentMethod : allMethods) {
			String methodName =  currentMethod.getName();
			System.out.println(methodName);
		}
		System.out.println("Printing field names:");
		Field[] allFields = stringClass.getDeclaredFields();
		for(Field currentField : allFields) {
			String fieldName = currentField.getName();
			System.out.println(fieldName);
		}
	}
	private static void printDepartmentClassInfo() {
		Class<Department> deptClass = Department.class;
		String className = deptClass.getName();
		System.out.println("Class Name: " + className);
		System.out.println("Printing method names: ");
		Method[] allMethods = deptClass.getDeclaredMethods();
		for(Method currentMethod : allMethods) {
			String methodName =  currentMethod.getName();
			System.out.println(methodName);
		}
		System.out.println("Printing field names:");
		Field[] allFields = deptClass.getDeclaredFields();
		for(Field currentField : allFields) {
			String fieldName = currentField.getName();
			System.out.println(fieldName);
		}
	}
	
	private static void printAnyClassInfo(Object obj) {
		Class currentClass = obj.getClass();
		System.out.println(currentClass.getName());
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		printStringClassInfo();
		System.out.println("------------------------------");
		printDepartmentClassInfo();
		System.out.println("------------------------------");
		printAnyClassInfo("25.2f");

	}

}
