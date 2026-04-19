package jarvis.atoms.primitives;

import jarvis.atoms.AbstractAtom;
import jarvis.atoms.ListAtom;
import jarvis.atoms.ObjectAtom;
import jarvis.atoms.StringAtom;
import jarvis.interpreter.JarvisInterpreter;

public class OperatorSetFunction extends PrimitiveOperationAtom{

        @Override
        protected AbstractAtom execute(JarvisInterpreter ji, ObjectAtom self) {

            if (ji.getArgCount() < 2) {

                return new StringAtom("Opération manquante.");

            }

            StringAtom attrb = (StringAtom) ji.getArg();
            AbstractAtom values =  ji.getArg();

            ListAtom parentList= (ListAtom)self.getJarvisClass().getAllAttributes();

            int pos = parentList.find(attrb);

            self.getValues().set(pos,values);


            return values;
        }

    @Override
    public String makeKey() {
        return "OperatorSetFunction";
    }

        @Override
        protected void init() {
            argCount = 2;

        }
    }

