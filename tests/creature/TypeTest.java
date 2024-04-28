package creature;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class TypeTest {
    
    @Test
    public void test_typeAffinite_when_AttTypeNull()
    {
        assertThrows(NullPointerException.class, () -> {
            Type.affinite(null, Type.TERRE);
        });
    }

    @Test
    public void test_typeAffinite_when_DefTypeNull()
    {
        assertThrows(NullPointerException.class, () -> {
            Type.affinite(Type.TERRE, null);
        });
    }

    @Test
    public void test_typeAffinite_when_AttTypeAndDefTypeNull()
    {
        assertThrows(NullPointerException.class, () -> {
            Type.affinite(null, null);
        });
    }

    @Test
    public void test_typeAffinite_when_AttTEREE__and__DefTERRE()
    {
        assertEquals(1, Type.affinite(Type.TERRE, Type.TERRE));
    }

    @Test
    public void test_typeAffinite_when_AttTEREE_and_DefEAU()
    {
        assertEquals(2, Type.affinite(Type.TERRE, Type.EAU));
    }

    @Test
    public void test_typeAffinite_when_AttTEREE_and_DefFEU()
    {
        assertEquals(1, Type.affinite(Type.TERRE, Type.FEU));
    }

    @Test
    public void test_typeAffinite_when_AttTEREE_and_DefAIR()
    {
        assertEquals(0, Type.affinite(Type.TERRE, Type.AIR));
    }

    @Test
    public void test_typeAffinite_when_AttEAU_and_DefTERRE()
    {
        assertEquals(0, Type.affinite(Type.EAU, Type.TERRE));
    }

    @Test
    public void test_typeAffinite_when_AttEAU_and_DefEAU()
    {
        assertEquals(1, Type.affinite(Type.EAU, Type.EAU));
    }

    @Test
    public void test_typeAffinite_when_AttEAU_and_DefFEU()
    {
        assertEquals(2, Type.affinite(Type.EAU, Type.FEU));
    }

    @Test
    public void test_typeAffinite_when_AttEAU_and_DefAIR()
    {
        assertEquals(1, Type.affinite(Type.EAU, Type.AIR));
    }

    @Test
    public void test_typeAffinite_when_AttFEU_and_DefTERRE()
    {
        assertEquals(1, Type.affinite(Type.FEU, Type.TERRE));
    }

    @Test
    public void test_typeAffinite_when_AttFEU_and_DefEAU()
    {
        assertEquals(0, Type.affinite(Type.FEU, Type.EAU));
    }

    @Test
    public void test_typeAffinite_when_AttFEU_and_DefFEU()
    {
        assertEquals(1, Type.affinite(Type.FEU, Type.FEU));
    }

    @Test
    public void test_typeAffinite_when_AttFEU_and_DefAIR()
    {
        assertEquals(2, Type.affinite(Type.FEU, Type.AIR));
    }

    @Test
    public void test_typeAffinite_when_AttAIR_and_DefTERRE()
    {
        assertEquals(2, Type.affinite(Type.AIR, Type.TERRE));
    }

    @Test
    public void test_typeAffinite_when_AttAIR_and_DefEAU()
    {
        assertEquals(1, Type.affinite(Type.AIR, Type.EAU));
    }

    @Test
    public void test_typeAffinite_when_AttAIR_and_DefFEU()
    {
        assertEquals(0, Type.affinite(Type.AIR, Type.FEU));
    }

    @Test
    public void test_typeAffinite_when_AttAIR_and_DefAIR()
    {
        assertEquals(1, Type.affinite(Type.AIR, Type.AIR));
    }
}