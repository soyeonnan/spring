package templates;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter // getter 메서드 만들어 줌
@Setter // setter 메서드 만들어 줌
@AllArgsConstructor // 멤버변수 전부를 매개변수로 받는 생성자
@NoArgsConstructor // 기본 생성자
public class LombokClass {
	//이름, 나이, 주소를 저장하는 용도
	private String name;
	private int age;
	private String addr;
}
