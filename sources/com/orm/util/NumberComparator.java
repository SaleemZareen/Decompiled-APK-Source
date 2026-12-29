package com.orm.util;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class NumberComparator implements Comparator<Object> {
    private static char a(String str, int i) {
        if (i >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i);
    }

    private int b(String str, String str2) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            char cA = a(str, i);
            char cA2 = a(str2, i2);
            if (!Character.isDigit(cA) && !Character.isDigit(cA2)) {
                return i3;
            }
            if (!Character.isDigit(cA)) {
                return -1;
            }
            if (!Character.isDigit(cA2)) {
                return 1;
            }
            if (cA < cA2) {
                if (i3 == 0) {
                    i3 = -1;
                }
            } else if (cA > cA2) {
                if (i3 == 0) {
                    i3 = 1;
                }
            } else if (cA == 0 && cA2 == 0) {
                return i3;
            }
            i++;
            i2++;
        }
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int iB;
        String string = obj.toString();
        String string2 = obj2.toString();
        int i = 0;
        int i2 = 0;
        while (true) {
            char cA = a(string, i);
            char cA2 = a(string2, i2);
            int i3 = 0;
            while (true) {
                if (!Character.isSpaceChar(cA) && cA != '0') {
                    break;
                }
                i3 = cA == '0' ? i3 + 1 : 0;
                i++;
                cA = a(string, i);
            }
            int i4 = 0;
            while (true) {
                if (!Character.isSpaceChar(cA2) && cA2 != '0') {
                    break;
                }
                i4 = cA2 == '0' ? i4 + 1 : 0;
                i2++;
                cA2 = a(string2, i2);
            }
            if (Character.isDigit(cA) && Character.isDigit(cA2) && (iB = b(string.substring(i), string2.substring(i2))) != 0) {
                return iB;
            }
            if (cA == 0 && cA2 == 0) {
                return i3 - i4;
            }
            if (cA < cA2) {
                return -1;
            }
            if (cA > cA2) {
                return 1;
            }
            i++;
            i2++;
        }
    }
}
