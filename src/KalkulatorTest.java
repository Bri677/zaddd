import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void suma() {
        Assertions.assertEquals(5,Kalkulator.suma(2,3));
    }
   @Test
    void  podziel(){
       Assertions.assertEquals(3,Kalkulator.podziel(12,4));

   }
   @Test
    void  testCzyPierwsza(){
       Assertions.assertTrue(Kalkulator.czyPierwsza(1));
   }
    @Test
    void  testCzyPierwszaparzysta(){
        Assertions.assertFalse(Kalkulator.czyPierwsza(2));
    }
}