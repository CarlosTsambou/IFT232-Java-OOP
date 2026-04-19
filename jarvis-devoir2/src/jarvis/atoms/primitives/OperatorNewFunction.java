package jarvis.atoms.primitives;

import jarvis.atoms.AbstractAtom;
import jarvis.atoms.ListAtom;
import jarvis.atoms.ObjectAtom;
import jarvis.interpreter.JarvisInterpreter;

import java.util.ArrayList;

public class OperatorNewFunction extends PrimitiveOperationAtom {

    public OperatorNewFunction() {
    }

    protected void init() {
        this.argCount = -1;
    }

    protected AbstractAtom execute(JarvisInterpreter ji, ObjectAtom self) {
        ListAtom allAttributes = (ListAtom)self.message(" allAttributes");
        ArrayList<AbstractAtom> data = new ArrayList();

        for(int i = 0; i < allAttributes.size(); ++i) {
            if (ji.getArgCount() <= 0) {
                throw new IllegalArgumentException("Operator new: Bad number of arguments. Expected " + allAttributes.size() + " got " + i);
            }

            data.add(ji.getArg());
        }

        ObjectAtom res = new ObjectAtom(self, data, ji);
        return res;
    }

    public String makeKey() {
        return "OperatorNewPrimitive";
    }

}
