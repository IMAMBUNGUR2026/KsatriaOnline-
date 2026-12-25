/*
 * Decompiled with CFR 0.152.
 */
public final class bk {
    static {
        new et("ObjectData vecSaveImage");
    }

    public static fe a(short s2) {
        fe fe2 = (fe)cn.o.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            cn.o.a("" + s2, fe2);
            Object object = "/resLocal/npc/" + s2 + ".png";
            if (s2 >= 500) {
                int n2 = s2 - 500;
                object = "/resLocal/npc/icon/" + n2 + ".png";
            }
            fe2.a = (object = aq.a((String)object)) == null ? bk.o((short)(s2 + 3000)) : object;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 3000));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe b(short s2) {
        fe fe2 = (fe)cn.n.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            cn.n.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/tree/" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o(s2) : aq2;
        } else if (!fu.B) {
            fe2.d = (int)(fu.ak / 1000L);
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d(s2);
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe c(short s2) {
        fe fe2 = (fe)au.K.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            au.K.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/mons/" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o((short)(s2 + 1000)) : aq2;
        } else if (!fu.B) {
            fe2.d = (int)(fu.ak / 1000L);
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 1000));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe d(short s2) {
        fe fe2 = (fe)bw.ac.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            bw.ac.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/icon/icon_" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o((short)(s2 + 2000)) : aq2;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 2000));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe e(short s2) {
        fe fe2 = (fe)bw.ad.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            bw.ad.a("" + s2, fe2);
            Object object = "/resLocal/potion/potionIcon_" + (s2 + 1 >= 10 ? String.valueOf(s2 + 1) : "0" + (s2 + 1)) + ".png";
            object = aq.a((String)object);
            fe2.a = object == null ? bk.o((short)(s2 + 4000)) : object;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 4000));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe f(short s2) {
        fe fe2 = (fe)bw.ae.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            bw.ae.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/iconq/" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o((short)(s2 + 5000)) : aq2;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 5000));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe g(short s2) {
        fe fe2 = (fe)bw.af.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            bw.af.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/material/" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o((short)(s2 + 5500)) : aq2;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 5500));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe h(short s2) {
        fe fe2 = (fe)ew.a.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            ew.a.a("" + s2, fe2);
            Object object = s2 < 10 ? "/resLocal/skill/iconSkill_0" + s2 + ".png" : "/resLocal/skill/iconSkill_" + s2 + ".png";
            object = aq.a((String)object);
            fe2.a = object == null ? bk.o((short)(s2 + 6000)) : object;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 6000));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe i(short s2) {
        fe fe2 = (fe)bw.ag.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            bw.ag.a("" + s2, fe2);
            Object object = "/resLocal/iconclan/" + s2 + ".png";
            if (s2 >= 500) {
                int n2 = s2 - 500;
                object = "/resLocal/iconclan/shop/" + n2 + ".png";
            }
            fe2.a = (object = aq.a((String)object)) == null ? bk.o((short)(s2 + 7000)) : object;
        } else if (!fu.B) {
            fe2.d = (int)(fu.ak / 1000L);
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 7000));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe j(short s2) {
        fe fe2 = (fe)bw.ah.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            bw.ah.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/iconclan/huyhieu/" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o((short)(s2 + 9500)) : aq2;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 9500));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    public static fe k(short s2) {
        fe fe2 = (fe)bw.ai.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            bw.ai.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/pet/icon/icon_pet_" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o((short)(s2 + 10000)) : aq2;
        }
        return fe2;
    }

    public static fe l(short s2) {
        fe fe2 = (fe)s.x.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            s.x.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/pet/" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o((short)(s2 + 10200)) : aq2;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 10200));
                fe2.e = 0;
            }
        }
        return fe2;
    }

    private static aq o(short s2) {
        Object object = null;
        String cfr_ignored_0 = "image" + s2;
        object = null;
        if (bk.m(s2)) {
            object = ak.a("image" + s2);
        }
        if (object == null) {
            q.a().d(s2);
            return null;
        }
        try {
            object = aq.a(object);
        }
        catch (Exception exception) {
            q.a().d(s2);
            return null;
        }
        return object;
    }

    public static boolean m(short s2) {
        return s2 >= 4000 && s2 < 5000 || s2 >= 3000 && s2 < 3500 || s2 >= 6000 && s2 < 7000;
    }

    public static void a(byte[] object, short s2) {
        try {
            ak.a("image" + s2, object);
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static void a(el el2) {
        Object object = el2;
        object = ((el)object).a.keys();
        while (object.hasMoreElements()) {
            String string = (String)object.nextElement();
            fe fe2 = (fe)el2.a(string);
            if (fu.ak / 1000L - (long)fe2.d <= 300L) continue;
            el2.a((Object)string);
        }
    }

    public static fe n(short s2) {
        fe fe2 = (fe)bw.aj.a("" + s2);
        if (fe2 == null) {
            fe2 = new fe();
            bw.aj.a("" + s2, fe2);
            aq aq2 = aq.a("/resLocal/mount/" + s2 + ".png");
            fe2.a = aq2 == null ? bk.o((short)(s2 + 10700)) : aq2;
        }
        if (fe2.a == null) {
            ++fe2.e;
            if (fe2.e >= 200) {
                q.a().d((short)(s2 + 10700));
                fe2.e = 0;
            }
        }
        return fe2;
    }
}

