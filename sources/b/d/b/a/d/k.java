package b.d.b.a.d;

import java.io.Serializable;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: DateTime.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Serializable {
    private static final TimeZone i = TimeZone.getTimeZone("GMT");
    private static final Pattern j = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d+)?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f2785f;
    private final boolean g;
    private final int h;

    public k(long j2) {
        this(false, j2, null);
    }

    private static void a(StringBuilder sb, int i2, int i3) {
        if (i2 < 0) {
            sb.append('-');
            i2 = -i2;
        }
        int i4 = i2;
        while (i4 > 0) {
            i4 /= 10;
            i3--;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            sb.append('0');
        }
        if (i2 != 0) {
            sb.append(i2);
        }
    }

    public static k b(String str) throws NumberFormatException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Matcher matcher = j.matcher(str);
        if (!matcher.matches()) {
            throw new NumberFormatException("Invalid date/time format: " + str);
        }
        int i7 = Integer.parseInt(matcher.group(1));
        int i8 = Integer.parseInt(matcher.group(2)) - 1;
        int i9 = Integer.parseInt(matcher.group(3));
        boolean z = matcher.group(4) != null;
        String strGroup = matcher.group(9);
        boolean z2 = strGroup != null;
        Integer numValueOf = null;
        if (z2 && !z) {
            throw new NumberFormatException("Invalid date/time format, cannot specify time zone shift without specifying time: " + str);
        }
        if (z) {
            int i10 = Integer.parseInt(matcher.group(5));
            i4 = Integer.parseInt(matcher.group(6));
            i5 = Integer.parseInt(matcher.group(7));
            if (matcher.group(8) != null) {
                double d2 = Integer.parseInt(matcher.group(8).substring(1));
                double dPow = Math.pow(10.0d, matcher.group(8).substring(1).length() - 3);
                Double.isNaN(d2);
                i2 = (int) (d2 / dPow);
            } else {
                i2 = 0;
            }
            i3 = i10;
        } else {
            z = z;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(i);
        gregorianCalendar.set(i7, i8, i9, i3, i4, i5);
        gregorianCalendar.set(14, i2);
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        if (z && z2) {
            if (Character.toUpperCase(strGroup.charAt(0)) == 'Z') {
                i6 = 0;
            } else {
                int i11 = (Integer.parseInt(matcher.group(11)) * 60) + Integer.parseInt(matcher.group(12));
                if (matcher.group(10).charAt(0) == '-') {
                    i11 = -i11;
                }
                i6 = i11;
                timeInMillis -= ((long) i6) * 60000;
            }
            numValueOf = Integer.valueOf(i6);
        }
        return new k(!z, timeInMillis, numValueOf);
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(i);
        gregorianCalendar.setTimeInMillis(this.f2785f + (((long) this.h) * 60000));
        a(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        a(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        a(sb, gregorianCalendar.get(5), 2);
        if (!this.g) {
            sb.append('T');
            a(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            a(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            a(sb, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                sb.append('.');
                a(sb, gregorianCalendar.get(14), 3);
            }
            int i2 = this.h;
            if (i2 == 0) {
                sb.append('Z');
            } else {
                if (i2 > 0) {
                    sb.append('+');
                } else {
                    sb.append('-');
                    i2 = -i2;
                }
                a(sb, i2 / 60, 2);
                sb.append(':');
                a(sb, i2 % 60, 2);
            }
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.g == kVar.g && this.f2785f == kVar.f2785f && this.h == kVar.h;
    }

    public int hashCode() {
        long[] jArr = new long[3];
        jArr[0] = this.f2785f;
        jArr[1] = this.g ? serialVersionUID : 0L;
        jArr[2] = this.h;
        return Arrays.hashCode(jArr);
    }

    public String toString() {
        return c();
    }

    public k(boolean z, long j2, Integer num) {
        this.g = z;
        this.f2785f = j2;
        this.h = z ? 0 : num == null ? TimeZone.getDefault().getOffset(j2) / 60000 : num.intValue();
    }
}
