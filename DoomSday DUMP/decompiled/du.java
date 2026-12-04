import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/*
 * Duplicate member names detected
 */
public final class du {
    private hk a;
    private hl a;
    private int a = 0;

    private static int a(LinkedList linkedList) {
        if (linkedList.size() == 0) {
            return -1;
        }
        return (Integer)linkedList.getFirst();
    }

    public final Object a(String object, av av2) {
        object = new StringReader((String)object);
        try {
            return this.a((Reader)object, av2);
        }
        catch (IOException iOException) {
            throw new fm(-1, 2, iOException);
        }
    }

    public final Object a(Reader linkedList, av av2) {
        Object object = this;
        ((du)object).a.a((Reader)((Object)linkedList));
        linkedList = object;
        ((du)object).a = null;
        ((du)((Object)linkedList)).a = 0;
        linkedList = new LinkedList<Integer>();
        LinkedList<Object> linkedList2 = new LinkedList<Object>();
        do {
            object = this;
            ((du)object).a = ((du)object).a.a();
            if (((du)object).a == null) {
                ((du)object).a = new hl(-1, null);
            }
            block1 : switch (this.a) {
                case 0: {
                    switch (this.a.a) {
                        case 0: {
                            this.a = 1;
                            linkedList.addFirst(this.a);
                            linkedList2.addFirst(this.a.a);
                            break block1;
                        }
                        case 1: {
                            this.a = 2;
                            linkedList.addFirst(this.a);
                            linkedList2.addFirst(du.a(av2));
                            break block1;
                        }
                        case 3: {
                            this.a = 3;
                            linkedList.addFirst(this.a);
                            linkedList2.addFirst(du.a(av2));
                            break block1;
                        }
                    }
                    this.a = -1;
                    break;
                }
                case 1: {
                    if (this.a.a == -1) {
                        return linkedList2.removeFirst();
                    }
                    throw new fm(this.a.a(), 1, this.a);
                }
                case 2: {
                    if (this.a.a == 5) break;
                    if (this.a.a == 0) {
                        if (this.a.a instanceof String) {
                            object = (String)this.a.a;
                            linkedList2.addFirst(object);
                            this.a = 4;
                            linkedList.addFirst(this.a);
                            break;
                        }
                        this.a = -1;
                        break;
                    }
                    if (this.a.a == 2) {
                        if (linkedList2.size() > 1) {
                            linkedList.removeFirst();
                            linkedList2.removeFirst();
                            this.a = du.a(linkedList);
                            break;
                        }
                        this.a = 1;
                        break;
                    }
                    this.a = -1;
                    break;
                }
                case 4: {
                    Object object2;
                    Map map;
                    if (this.a.a == 6) break;
                    if (this.a.a == 0) {
                        linkedList.removeFirst();
                        object = (String)linkedList2.removeFirst();
                        ((Map)linkedList2.getFirst()).put(object, this.a.a);
                        this.a = du.a(linkedList);
                        break;
                    }
                    if (this.a.a == 3) {
                        linkedList.removeFirst();
                        object = (String)linkedList2.removeFirst();
                        map = (Map)linkedList2.getFirst();
                        object2 = du.a(av2);
                        map.put(object, object2);
                        this.a = 3;
                        linkedList.addFirst(this.a);
                        linkedList2.addFirst(object2);
                        break;
                    }
                    if (this.a.a == 1) {
                        linkedList.removeFirst();
                        object = (String)linkedList2.removeFirst();
                        map = (Map)linkedList2.getFirst();
                        object2 = du.a(av2);
                        map.put(object, object2);
                        this.a = 2;
                        linkedList.addFirst(this.a);
                        linkedList2.addFirst(object2);
                        break;
                    }
                    this.a = -1;
                    break;
                }
                case 3: {
                    Object object2;
                    if (this.a.a == 5) break;
                    if (this.a.a == 0) {
                        ((List)linkedList2.getFirst()).add(this.a.a);
                        break;
                    }
                    if (this.a.a == 4) {
                        if (linkedList2.size() > 1) {
                            linkedList.removeFirst();
                            linkedList2.removeFirst();
                            this.a = du.a(linkedList);
                            break;
                        }
                        this.a = 1;
                        break;
                    }
                    if (this.a.a == 1) {
                        object2 = (List)linkedList2.getFirst();
                        object = du.a(av2);
                        object2.add(object);
                        this.a = 2;
                        linkedList.addFirst(this.a);
                        linkedList2.addFirst(object);
                        break;
                    }
                    if (this.a.a == 3) {
                        object2 = (List)linkedList2.getFirst();
                        object = du.a(av2);
                        object2.add(object);
                        this.a = 3;
                        linkedList.addFirst(this.a);
                        linkedList2.addFirst(object);
                        break;
                    }
                    this.a = -1;
                    break;
                }
                case -1: {
                    throw new fm(this.a.a(), 1, this.a);
                }
            }
            if (this.a != -1) continue;
            throw new fm(this.a.a(), 1, this.a);
        } while (this.a.a != -1);
        throw new fm(this.a.a(), 1, this.a);
    }

    private static Map a(av object) {
        if (object == null) {
            return new dt();
        }
        if ((object = object.a()) == null) {
            return new dt();
        }
        return object;
    }

    private static List a(av object) {
        if (object == null) {
            return new dr();
        }
        if ((object = object.a()) == null) {
            return new dr();
        }
        return object;
    }
}
