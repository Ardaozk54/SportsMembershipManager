package comparator;

import java.util.Comparator;
import model.Membership;

public class MemberIdComparator implements Comparator<Membership> {
    
    @Override
    public int compare(Membership m1, Membership m2) {
        return m1.getMemberId() - m2.getMemberId();
    }
}
