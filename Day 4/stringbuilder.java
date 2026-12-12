public class stringbuilder{
	public static void main(String[] args){
		StringBuilder sb= new StringBuilder("Hello");
		System.out.println(sb.append(" Java"));
		System.out.println(sb.insert(0,"Hi "));
		System.out.println(sb.delete(0,2));
		System.out.println(sb.deleteCharAt(0));
		System.out.println(sb.replace(0,4,"w"));
		sb.setCharAt(0,'t');
		System.out.println(sb);
		System.out.println(sb.charAt(0));
		System.out.println(sb.length());
		System.out.println(sb.capacity());
		sb.ensureCapacity(256);
		sb.setLength(100);
		System.out.println(sb.substring(3,7));
		System.out.println(sb.indexOf("a"));
		System.out.println(sb.lastIndexOf("a"));
		System.out.println(sb.toString());
	}
}