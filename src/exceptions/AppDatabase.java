package exceptions;

public class AppDatabase {

	public static void main(String[] args) {
//		Database db = null;

		try (Database db = new Database("abc")) {
//			db = new Database(null);
			db.getData();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

//		finally {
//			try {
//				db.close();
//				
//			}
//			catch(NullPointerException e) {
//				System.out.println(e.getMessage());
//			}
//			
//			catch (Exception e) {
////				e.printStackTrace();
//				System.out.println(e.getMessage());
//			}

	}
}
