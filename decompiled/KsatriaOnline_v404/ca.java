/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;

public class ca {
    public static final short a = 0;
    public static final short b = 1000;
    public static final short c = 2000;
    public static final short d = 3000;
    public static final short e = 4000;
    public static final short f = 5000;
    public static final short g = 5500;
    public static final short h = 6000;
    public static final short i = 7000;
    public static final short j = 9500;
    public static final short k = 9999;
    public static final short l = 10000;
    public static final short m = 10200;
    public static final short n = 10400;
    public static final short o = 10500;
    public static final short p = 10600;
    public static final short q = 10700;
    public static final short r = 13000;
    public static t s = new t("ObjectData vecSaveImage");

    public static fi a(short s2) {
        fi fi2 = (fi)cx.q.a("" + s2);
        if (fi2 == null) {
            p p2;
            fi2 = new fi();
            cx.q.a("" + s2, fi2);
            String string = "/resLocal/npc/" + s2 + ".png";
            if (s2 >= 500) {
                int n2 = s2 - 500;
                string = "/resLocal/npc/icon/" + n2 + ".png";
            }
            fi2.a = (p2 = p.c(string)) == null ? ca.m((short)(s2 + 3000)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 3000));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi b(short s2) {
        fi fi2 = (fi)cx.p.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            cx.p.a("" + s2, fi2);
            p p2 = p.c("/resLocal/tree/" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 0)) : p2;
        } else if (!eq.I) {
            fi2.d = (int)(eq.au / 1000L);
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 0));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi c(short s2) {
        fi fi2 = (fi)bh.M.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            bh.M.a("" + s2, fi2);
            p p2 = p.c("/resLocal/mons/" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 1000)) : p2;
        } else if (!eq.I) {
            fi2.d = (int)(eq.au / 1000L);
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 1000));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi d(short s2) {
        fi fi2 = (fi)aw.ap.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            aw.ap.a("" + s2, fi2);
            p p2 = p.c("/resLocal/icon/icon_" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 2000)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 2000));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi e(short s2) {
        fi fi2 = (fi)aw.aq.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            aw.aq.a("" + s2, fi2);
            String string = "/resLocal/potion/potionIcon_" + (s2 + 1 >= 10 ? s2 + 1 + "" : "0" + (s2 + 1)) + ".png";
            p p2 = p.c(string);
            fi2.a = p2 == null ? ca.m((short)(s2 + 4000)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 4000));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi f(short s2) {
        fi fi2 = (fi)aw.ar.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            aw.ar.a("" + s2, fi2);
            p p2 = p.c("/resLocal/iconq/" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 5000)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 5000));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi g(short s2) {
        fi fi2 = (fi)aw.as.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            aw.as.a("" + s2, fi2);
            p p2 = p.c("/resLocal/material/" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 5500)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 5500));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi h(short s2) {
        fi fi2 = (fi)gb.a.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            gb.a.a("" + s2, fi2);
            String string = s2 < 10 ? "/resLocal/skill/iconSkill_0" + s2 + ".png" : "/resLocal/skill/iconSkill_" + s2 + ".png";
            p p2 = p.c(string);
            fi2.a = p2 == null ? ca.m((short)(s2 + 6000)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 6000));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi i(short s2) {
        fi fi2 = (fi)aw.at.a("" + s2);
        if (fi2 == null) {
            p p2;
            fi2 = new fi();
            aw.at.a("" + s2, fi2);
            String string = "/resLocal/iconclan/" + s2 + ".png";
            if (s2 >= 500) {
                int n2 = s2 - 500;
                string = "/resLocal/iconclan/shop/" + n2 + ".png";
            }
            fi2.a = (p2 = p.c(string)) == null ? ca.m((short)(s2 + 7000)) : p2;
        } else if (!eq.I) {
            fi2.d = (int)(eq.au / 1000L);
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 7000));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi j(short s2) {
        fi fi2 = (fi)aw.au.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            aw.au.a("" + s2, fi2);
            p p2 = p.c("/resLocal/iconclan/huyhieu/" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 9500)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 9500));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static fi k(short s2) {
        fi fi2 = (fi)aw.av.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            aw.av.a("" + s2, fi2);
            p p2 = p.c("/resLocal/pet/icon/icon_pet_" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 10000)) : p2;
        }
        return fi2;
    }

    public static fi l(short s2) {
        fi fi2 = (fi)cg.gG.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            cg.gG.a("" + s2, fi2);
            p p2 = p.c("/resLocal/pet/" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 10200)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 10200));
                fi2.e = 0;
            }
        }
        return fi2;
    }

    public static p m(short s2) {
        p p2 = null;
        String string = "image" + s2;
        byte[] byArray = null;
        if (ca.n(s2)) {
            byArray = ez.a("image" + s2);
        }
        if (byArray == null) {
            gq.a().e(s2);
            return p2;
        }
        try {
            p2 = p.a(byArray, 0, byArray.length, string);
        }
        catch (Exception exception) {
            gq.a().e(s2);
            return null;
        }
        return p2;
    }

    public static boolean n(short s2) {
        return s2 >= 4000 && s2 < 5000 || s2 >= 3000 && s2 < 3500 || s2 >= 6000 && s2 < 7000;
    }

    public static void a(byte[] byArray, short s2) {
        try {
            ez.a("image" + s2, byArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void a(o o2) {
        Enumeration enumeration = o2.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            fi fi2 = (fi)o2.a(string);
            if (eq.au / 1000L - (long)fi2.d <= 300L) continue;
            if (fi2.a != null) {
                fi2.a.a();
            }
            o2.c(string);
        }
    }

    public static fi o(short s2) {
        fi fi2 = (fi)aw.aw.a("" + s2);
        if (fi2 == null) {
            fi2 = new fi();
            aw.aw.a("" + s2, fi2);
            p p2 = p.c("/resLocal/mount/" + s2 + ".png");
            fi2.a = p2 == null ? ca.m((short)(s2 + 10700)) : p2;
        }
        if (fi2.a == null) {
            ++fi2.e;
            if (fi2.e >= 200) {
                gq.a().e((short)(s2 + 10700));
                fi2.e = 0;
            }
        }
        return fi2;
    }
}

