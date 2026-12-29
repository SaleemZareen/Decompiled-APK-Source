package com.google.zxing.i;

import com.google.zxing.WriterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: Code128Writer.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n {

    /* JADX INFO: compiled from: Code128Writer.java */
    private enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    private static int f(CharSequence charSequence, int i, int i2) {
        a aVarG;
        a aVarG2;
        char cCharAt;
        a aVarG3 = g(charSequence, i);
        a aVar = a.ONE_DIGIT;
        if (aVarG3 == aVar) {
            return 100;
        }
        a aVar2 = a.UNCODABLE;
        if (aVarG3 == aVar2) {
            if (i >= charSequence.length() || ((cCharAt = charSequence.charAt(i)) >= ' ' && (i2 != 101 || cCharAt >= '`'))) {
                return 100;
            }
            return R.styleable.AppCompatTheme_textAppearanceListItem;
        }
        if (i2 == 99) {
            return 99;
        }
        if (i2 != 100) {
            if (aVarG3 == a.FNC_1) {
                aVarG3 = g(charSequence, i + 1);
            }
            return aVarG3 == a.TWO_DIGITS ? 99 : 100;
        }
        a aVar3 = a.FNC_1;
        if (aVarG3 == aVar3 || (aVarG = g(charSequence, i + 2)) == aVar2 || aVarG == aVar) {
            return 100;
        }
        if (aVarG == aVar3) {
            return g(charSequence, i + 3) == a.TWO_DIGITS ? 99 : 100;
        }
        int i3 = i + 4;
        while (true) {
            aVarG2 = g(charSequence, i3);
            if (aVarG2 != a.TWO_DIGITS) {
                break;
            }
            i3 += 2;
        }
        return aVarG2 == a.ONE_DIGIT ? 100 : 99;
    }

    private static a g(CharSequence charSequence, int i) {
        int length = charSequence.length();
        if (i >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i2 = i + 1;
        if (i2 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i2);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? a.ONE_DIGIT : a.TWO_DIGITS;
    }

    @Override // com.google.zxing.i.n, com.google.zxing.e
    public com.google.zxing.g.b a(String str, com.google.zxing.a aVar, int i, int i2, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.CODE_128) {
            return super.a(str, aVar, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(aVar)));
    }

    @Override // com.google.zxing.i.n
    public boolean[] c(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int iB = 0;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(cCharAt)));
                    }
                    break;
                    break;
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (true) {
            int i6 = R.styleable.AppCompatTheme_textAppearanceListItemSmall;
            if (i2 >= length) {
                break;
            }
            int iF = f(str, i2, i4);
            int iCharAt = 100;
            if (iF == i4) {
                switch (str.charAt(i2)) {
                    case 241:
                        iCharAt = R.styleable.AppCompatTheme_textAppearanceListItemSecondary;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i4 == 101) {
                            iCharAt = R.styleable.AppCompatTheme_textAppearanceListItem;
                        }
                        break;
                    default:
                        if (i4 == 100) {
                            iCharAt = str.charAt(i2) - ' ';
                        } else if (i4 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i2, i2 + 2));
                            i2++;
                        } else {
                            iCharAt = str.charAt(i2) - ' ';
                            if (iCharAt < 0) {
                                iCharAt += 96;
                            }
                        }
                        break;
                }
                i2++;
            } else {
                if (i4 != 0) {
                    i6 = iF;
                } else if (iF == 100) {
                    i6 = R.styleable.AppCompatTheme_textAppearancePopupMenuHeader;
                } else if (iF != 101) {
                    i6 = R.styleable.AppCompatTheme_textAppearanceSearchResultSubtitle;
                }
                iCharAt = i6;
                i4 = iF;
            }
            arrayList.add(c.f9944a[iCharAt]);
            i3 += iCharAt * i5;
            if (i2 != 0) {
                i5++;
            }
        }
        int i7 = i3 % R.styleable.AppCompatTheme_textAppearanceListItemSmall;
        int[][] iArr = c.f9944a;
        arrayList.add(iArr[i7]);
        arrayList.add(iArr[106]);
        int i8 = 0;
        for (int[] iArr2 : arrayList) {
            for (int i9 : iArr2) {
                i8 += i9;
            }
        }
        boolean[] zArr = new boolean[i8];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iB += n.b(zArr, iB, (int[]) it.next(), true);
        }
        return zArr;
    }
}
