package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    static final PorterDuff.Mode j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f1517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f1519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1521f;
    public ColorStateList g;
    PorterDuff.Mode h;
    public String i;

    public IconCompat() {
        this.f1516a = -1;
        this.f1518c = null;
        this.f1519d = null;
        this.f1520e = 0;
        this.f1521f = 0;
        this.g = null;
        this.h = j;
        this.i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f2 = iMin;
        float f3 = 0.5f * f2;
        float f4 = 0.9166667f * f3;
        if (z) {
            float f5 = 0.010416667f * f2;
            paint.setColor(0);
            paint.setShadowLayer(f5, 0.0f, f2 * 0.020833334f, 1023410176);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.setShadowLayer(f5, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f3, f3, f4, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2, (-(bitmap.getHeight() - iMin)) / 2);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f3, f3, f4, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Resources resources, String str, int i) {
        if (str == null) {
            throw new IllegalArgumentException("Package must not be null.");
        }
        if (i == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f1520e = i;
        if (resources != null) {
            try {
                iconCompat.f1517b = resources.getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f1517b = str;
        }
        return iconCompat;
    }

    private static int d(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        }
    }

    private static String f(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getResPackage();
        }
        try {
            return (String) icon.getClass().getMethod("getResPackage", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon package", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon package", e4);
            return null;
        }
    }

    private static int h(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getType();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e2);
            return -1;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e3);
            return -1;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon type " + icon, e4);
            return -1;
        }
    }

    private static Uri j(Icon icon) {
        if (Build.VERSION.SDK_INT >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon uri", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        }
    }

    private InputStream k(Context context) {
        Uri uriI = i();
        String scheme = uriI.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriI);
            } catch (Exception e2) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriI, e2);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f1517b));
        } catch (FileNotFoundException e3) {
            Log.w("IconCompat", "Unable to load image from path: " + uriI, e3);
            return null;
        }
    }

    private static String p(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public int c() {
        int i = this.f1516a;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            return d((Icon) this.f1517b);
        }
        if (i == 2) {
            return this.f1520e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String e() {
        int i = this.f1516a;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            return f((Icon) this.f1517b);
        }
        if (i == 2) {
            return ((String) this.f1517b).split(":", -1)[0];
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i = this.f1516a;
        return (i != -1 || Build.VERSION.SDK_INT < 23) ? i : h((Icon) this.f1517b);
    }

    public Uri i() {
        int i = this.f1516a;
        if (i == -1 && Build.VERSION.SDK_INT >= 23) {
            return j((Icon) this.f1517b);
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.f1517b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public void l() {
        this.h = PorterDuff.Mode.valueOf(this.i);
        switch (this.f1516a) {
            case com.google.android.gms.common.api.b.SUCCESS_CACHE /* -1 */:
                Parcelable parcelable = this.f1519d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f1517b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f1519d;
                if (parcelable2 != null) {
                    this.f1517b = parcelable2;
                    return;
                }
                byte[] bArr = this.f1518c;
                this.f1517b = bArr;
                this.f1516a = 3;
                this.f1520e = 0;
                this.f1521f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                this.f1517b = new String(this.f1518c, Charset.forName("UTF-16"));
                return;
            case 3:
                this.f1517b = this.f1518c;
                return;
        }
    }

    public void m(boolean z) {
        this.i = this.h.name();
        switch (this.f1516a) {
            case com.google.android.gms.common.api.b.SUCCESS_CACHE /* -1 */:
                if (z) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f1519d = (Parcelable) this.f1517b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z) {
                    this.f1519d = (Parcelable) this.f1517b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f1517b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f1518c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f1518c = ((String) this.f1517b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f1518c = (byte[]) this.f1517b;
                return;
            case 4:
            case 6:
                this.f1518c = this.f1517b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    @Deprecated
    public Icon n() {
        return o(null);
    }

    public Icon o(Context context) {
        Icon iconCreateWithBitmap;
        switch (this.f1516a) {
            case com.google.android.gms.common.api.b.SUCCESS_CACHE /* -1 */:
                return (Icon) this.f1517b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.f1517b);
                break;
            case 2:
                iconCreateWithBitmap = Icon.createWithResource(e(), this.f1520e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) this.f1517b, this.f1520e, this.f1521f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) this.f1517b);
                break;
            case 5:
                iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(a((Bitmap) this.f1517b, false)) : Icon.createWithAdaptiveBitmap((Bitmap) this.f1517b);
                break;
            case 6:
                if (context == null) {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + i());
                }
                InputStream inputStreamK = k(context);
                if (inputStreamK == null) {
                    throw new IllegalStateException("Cannot load adaptive icon from uri: " + i());
                }
                if (Build.VERSION.SDK_INT < 26) {
                    iconCreateWithBitmap = Icon.createWithBitmap(a(BitmapFactory.decodeStream(inputStreamK), false));
                } else {
                    iconCreateWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(inputStreamK));
                }
                break;
                break;
        }
        ColorStateList colorStateList = this.g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.h;
        if (mode != j) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public String toString() {
        if (this.f1516a == -1) {
            return String.valueOf(this.f1517b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(p(this.f1516a));
        switch (this.f1516a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1517b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f1517b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(e());
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1520e);
                if (this.f1521f != 0) {
                    sb.append(" off=");
                    sb.append(this.f1521f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1517b);
                break;
        }
        if (this.g != null) {
            sb.append(" tint=");
            sb.append(this.g);
        }
        if (this.h != j) {
            sb.append(" mode=");
            sb.append(this.h);
        }
        sb.append(")");
        return sb.toString();
    }

    private IconCompat(int i) {
        this.f1516a = -1;
        this.f1518c = null;
        this.f1519d = null;
        this.f1520e = 0;
        this.f1521f = 0;
        this.g = null;
        this.h = j;
        this.i = null;
        this.f1516a = i;
    }
}
