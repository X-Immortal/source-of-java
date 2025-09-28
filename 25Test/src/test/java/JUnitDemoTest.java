import com.JUnitDemo;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

// 单元测试类
// 测试的原则：不能污染原数据
public class JUnitDemoTest {
    // 在测试方法执行前调用，可以保存原数据
    @Before
    public void beforeMethod() {
        System.out.println("Before");
    }

    // 在测试方法中调用被测试方法
    @Test
    public void method() {
        JUnitDemo jd = new JUnitDemo();
        // 实际返回结果
        int result = jd.add(2, 10);
        // 预期返回结果
        int expected = 12;
        // 断言，比较实际结果和预期结果是否相等
        Assert.assertEquals("add方法出错了", expected, result);
    }

    // 在测试方法执行后调用，可以恢复原数据
    @After
    public void afterMethod() {
        System.out.println("After");
    }
}
