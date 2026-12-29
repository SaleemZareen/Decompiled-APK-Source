package org.apache.commons.logging;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.security.AccessController;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: LogFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static PrintStream f12408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f12409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ClassLoader f12410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static Hashtable f12411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static volatile h f12412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static /* synthetic */ Class f12413f;

    static {
        String strB;
        Class clsC = f12413f;
        if (clsC == null) {
            clsC = c("org.apache.commons.logging.LogFactory");
            f12413f = clsC;
        }
        ClassLoader classLoaderH = h(clsC);
        f12410c = classLoaderH;
        if (classLoaderH == null) {
            strB = "BOOTLOADER";
        } else {
            try {
                strB = B(classLoaderH);
            } catch (SecurityException unused) {
                strB = "UNKNOWN";
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[LogFactory from ");
        stringBuffer.append(strB);
        stringBuffer.append("] ");
        f12409b = stringBuffer.toString();
        f12408a = v();
        Class clsC2 = f12413f;
        if (clsC2 == null) {
            clsC2 = c("org.apache.commons.logging.LogFactory");
            f12413f = clsC2;
        }
        x(clsC2);
        f12411d = e();
        if (w()) {
            y("BOOTSTRAP COMPLETED");
        }
    }

    protected h() {
    }

    protected static h A(String str, ClassLoader classLoader, ClassLoader classLoader2) throws LogConfigurationException {
        Object objDoPrivileged = AccessController.doPrivileged(new c(str, classLoader));
        if (objDoPrivileged instanceof LogConfigurationException) {
            LogConfigurationException logConfigurationException = (LogConfigurationException) objDoPrivileged;
            if (!w()) {
                throw logConfigurationException;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("An error occurred while loading the factory class:");
            stringBuffer.append(logConfigurationException.getMessage());
            y(stringBuffer.toString());
            throw logConfigurationException;
        }
        if (w()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Created object ");
            stringBuffer2.append(B(objDoPrivileged));
            stringBuffer2.append(" to manage classloader ");
            stringBuffer2.append(B(classLoader2));
            y(stringBuffer2.toString());
        }
        return (h) objDoPrivileged;
    }

    public static String B(Object obj) {
        if (obj == null) {
            return "null";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append("@");
        stringBuffer.append(System.identityHashCode(obj));
        return stringBuffer.toString();
    }

    private static String D(String str) {
        if (str == null) {
            return null;
        }
        return str.trim();
    }

    private static void b(ClassLoader classLoader, h hVar) {
        if (hVar != null) {
            if (classLoader == null) {
                f12412e = hVar;
            } else {
                f12411d.put(classLoader, hVar);
            }
        }
    }

    static /* synthetic */ Class c(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError(e2.getMessage());
        }
    }

    protected static Object d(String str, ClassLoader classLoader) {
        Class<?> clsLoadClass = null;
        try {
            if (classLoader != null) {
                try {
                    try {
                        clsLoadClass = classLoader.loadClass(str);
                        Class clsC = f12413f;
                        if (clsC == null) {
                            clsC = c("org.apache.commons.logging.LogFactory");
                            f12413f = clsC;
                        }
                        if (clsC.isAssignableFrom(clsLoadClass)) {
                            if (w()) {
                                StringBuffer stringBuffer = new StringBuffer();
                                stringBuffer.append("Loaded class ");
                                stringBuffer.append(clsLoadClass.getName());
                                stringBuffer.append(" from classloader ");
                                stringBuffer.append(B(classLoader));
                                y(stringBuffer.toString());
                            }
                        } else if (w()) {
                            StringBuffer stringBuffer2 = new StringBuffer();
                            stringBuffer2.append("Factory class ");
                            stringBuffer2.append(clsLoadClass.getName());
                            stringBuffer2.append(" loaded from classloader ");
                            stringBuffer2.append(B(clsLoadClass.getClassLoader()));
                            stringBuffer2.append(" does not extend '");
                            Class clsC2 = f12413f;
                            if (clsC2 == null) {
                                clsC2 = c("org.apache.commons.logging.LogFactory");
                                f12413f = clsC2;
                            }
                            stringBuffer2.append(clsC2.getName());
                            stringBuffer2.append("' as loaded by this classloader.");
                            y(stringBuffer2.toString());
                            z("[BAD CL TREE] ", classLoader);
                        }
                        return (h) clsLoadClass.newInstance();
                    } catch (ClassNotFoundException e2) {
                        if (classLoader == f12410c) {
                            if (w()) {
                                StringBuffer stringBuffer3 = new StringBuffer();
                                stringBuffer3.append("Unable to locate any class called '");
                                stringBuffer3.append(str);
                                stringBuffer3.append("' via classloader ");
                                stringBuffer3.append(B(classLoader));
                                y(stringBuffer3.toString());
                            }
                            throw e2;
                        }
                    }
                } catch (ClassCastException unused) {
                    if (classLoader == f12410c) {
                        boolean zU = u(clsLoadClass);
                        StringBuffer stringBuffer4 = new StringBuffer();
                        stringBuffer4.append("The application has specified that a custom LogFactory implementation ");
                        stringBuffer4.append("should be used but Class '");
                        stringBuffer4.append(str);
                        stringBuffer4.append("' cannot be converted to '");
                        Class clsC3 = f12413f;
                        if (clsC3 == null) {
                            clsC3 = c("org.apache.commons.logging.LogFactory");
                            f12413f = clsC3;
                        }
                        stringBuffer4.append(clsC3.getName());
                        stringBuffer4.append("'. ");
                        if (zU) {
                            stringBuffer4.append("The conflict is caused by the presence of multiple LogFactory classes ");
                            stringBuffer4.append("in incompatible classloaders. ");
                            stringBuffer4.append("Background can be found in http://commons.apache.org/logging/tech.html. ");
                            stringBuffer4.append("If you have not explicitly specified a custom LogFactory then it is likely ");
                            stringBuffer4.append("that the container has set one without your knowledge. ");
                            stringBuffer4.append("In this case, consider using the commons-logging-adapters.jar file or ");
                            stringBuffer4.append("specifying the standard LogFactory from the command line. ");
                        } else {
                            stringBuffer4.append("Please check the custom implementation. ");
                        }
                        stringBuffer4.append("Help can be found @http://commons.apache.org/logging/troubleshooting.html.");
                        if (w()) {
                            y(stringBuffer4.toString());
                        }
                        throw new ClassCastException(stringBuffer4.toString());
                    }
                } catch (NoClassDefFoundError e3) {
                    if (classLoader == f12410c) {
                        if (w()) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("Class '");
                            stringBuffer5.append(str);
                            stringBuffer5.append("' cannot be loaded");
                            stringBuffer5.append(" via classloader ");
                            stringBuffer5.append(B(classLoader));
                            stringBuffer5.append(" - it depends on some other class that cannot be found.");
                            y(stringBuffer5.toString());
                        }
                        throw e3;
                    }
                }
            }
            if (w()) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append("Unable to load factory class via classloader ");
                stringBuffer6.append(B(classLoader));
                stringBuffer6.append(" - trying the classloader associated with this LogFactory.");
                y(stringBuffer6.toString());
            }
            return (h) Class.forName(str).newInstance();
        } catch (Exception e4) {
            if (w()) {
                y("Unable to create LogFactory instance.");
            }
            if (clsLoadClass != null) {
                Class clsC4 = f12413f;
                if (clsC4 == null) {
                    clsC4 = c("org.apache.commons.logging.LogFactory");
                    f12413f = clsC4;
                }
                if (!clsC4.isAssignableFrom(clsLoadClass)) {
                    return new LogConfigurationException("The chosen LogFactory implementation does not extend LogFactory. Please check your configuration.", e4);
                }
            }
            return new LogConfigurationException(e4);
        }
    }

    private static final Hashtable e() {
        String strS;
        Hashtable hashtable = null;
        try {
            strS = s("org.apache.commons.logging.LogFactory.HashtableImpl", null);
        } catch (SecurityException unused) {
            strS = null;
        }
        if (strS == null) {
            strS = "org.apache.commons.logging.impl.WeakHashtable";
        }
        try {
            hashtable = (Hashtable) Class.forName(strS).newInstance();
        } catch (Throwable th) {
            t(th);
            if (!"org.apache.commons.logging.impl.WeakHashtable".equals(strS)) {
                if (w()) {
                    y("[ERROR] LogFactory: Load of custom hashtable failed");
                } else {
                    System.err.println("[ERROR] LogFactory: Load of custom hashtable failed");
                }
            }
        }
        return hashtable == null ? new Hashtable() : hashtable;
    }

    protected static ClassLoader f() throws LogConfigurationException {
        try {
            return Thread.currentThread().getContextClassLoader();
        } catch (SecurityException unused) {
            return null;
        }
    }

    private static h g(ClassLoader classLoader) {
        return classLoader == null ? f12412e : (h) f12411d.get(classLoader);
    }

    protected static ClassLoader h(Class cls) {
        try {
            return cls.getClassLoader();
        } catch (SecurityException e2) {
            if (w()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Unable to get classloader for class '");
                stringBuffer.append(cls);
                stringBuffer.append("' due to security restrictions - ");
                stringBuffer.append(e2.getMessage());
                y(stringBuffer.toString());
            }
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    private static final Properties i(ClassLoader classLoader, String str) {
        URL url;
        Properties properties = null;
        try {
            Enumeration enumerationR = r(classLoader, str);
            if (enumerationR == null) {
                return null;
            }
            url = null;
            double d2 = 0.0d;
            while (enumerationR.hasMoreElements()) {
                try {
                    URL url2 = (URL) enumerationR.nextElement();
                    Properties propertiesP = p(url2);
                    if (propertiesP != null) {
                        if (properties == null) {
                            try {
                                String property = propertiesP.getProperty("priority");
                                d2 = property != null ? Double.parseDouble(property) : 0.0d;
                                if (w()) {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append("[LOOKUP] Properties file found at '");
                                    stringBuffer.append(url2);
                                    stringBuffer.append("'");
                                    stringBuffer.append(" with priority ");
                                    stringBuffer.append(d2);
                                    y(stringBuffer.toString());
                                }
                                url = url2;
                                properties = propertiesP;
                            } catch (SecurityException unused) {
                                url = url2;
                                properties = propertiesP;
                                if (w()) {
                                    y("SecurityException thrown while trying to find/read config files.");
                                }
                                if (w()) {
                                    if (properties == null) {
                                        StringBuffer stringBuffer2 = new StringBuffer();
                                        stringBuffer2.append("[LOOKUP] No properties file of name '");
                                        stringBuffer2.append(str);
                                        stringBuffer2.append("' found.");
                                        y(stringBuffer2.toString());
                                    } else {
                                        StringBuffer stringBuffer3 = new StringBuffer();
                                        stringBuffer3.append("[LOOKUP] Properties file of name '");
                                        stringBuffer3.append(str);
                                        stringBuffer3.append("' found at '");
                                        stringBuffer3.append(url);
                                        stringBuffer3.append('\"');
                                        y(stringBuffer3.toString());
                                    }
                                }
                                return properties;
                            }
                        } else {
                            String property2 = propertiesP.getProperty("priority");
                            double d3 = property2 != null ? Double.parseDouble(property2) : 0.0d;
                            if (d3 > d2) {
                                if (w()) {
                                    StringBuffer stringBuffer4 = new StringBuffer();
                                    stringBuffer4.append("[LOOKUP] Properties file at '");
                                    stringBuffer4.append(url2);
                                    stringBuffer4.append("'");
                                    stringBuffer4.append(" with priority ");
                                    stringBuffer4.append(d3);
                                    stringBuffer4.append(" overrides file at '");
                                    stringBuffer4.append(url);
                                    stringBuffer4.append("'");
                                    stringBuffer4.append(" with priority ");
                                    stringBuffer4.append(d2);
                                    y(stringBuffer4.toString());
                                }
                                url = url2;
                                properties = propertiesP;
                                d2 = d3;
                            } else if (w()) {
                                StringBuffer stringBuffer5 = new StringBuffer();
                                stringBuffer5.append("[LOOKUP] Properties file at '");
                                stringBuffer5.append(url2);
                                stringBuffer5.append("'");
                                stringBuffer5.append(" with priority ");
                                stringBuffer5.append(d3);
                                stringBuffer5.append(" does not override file at '");
                                stringBuffer5.append(url);
                                stringBuffer5.append("'");
                                stringBuffer5.append(" with priority ");
                                stringBuffer5.append(d2);
                                y(stringBuffer5.toString());
                            }
                        }
                    }
                } catch (SecurityException unused2) {
                }
            }
            if (w()) {
                if (properties == null) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("[LOOKUP] No properties file of name '");
                    stringBuffer6.append(str);
                    stringBuffer6.append("' found.");
                    y(stringBuffer6.toString());
                } else {
                    StringBuffer stringBuffer7 = new StringBuffer();
                    stringBuffer7.append("[LOOKUP] Properties file of name '");
                    stringBuffer7.append(str);
                    stringBuffer7.append("' found at '");
                    stringBuffer7.append(url);
                    stringBuffer7.append('\"');
                    y(stringBuffer7.toString());
                }
            }
            return properties;
        } catch (SecurityException unused3) {
            url = null;
        }
    }

    private static ClassLoader j() throws LogConfigurationException {
        return (ClassLoader) AccessController.doPrivileged(new b());
    }

    public static h k() throws LogConfigurationException {
        BufferedReader bufferedReader;
        String property;
        ClassLoader classLoaderJ = j();
        if (classLoaderJ == null && w()) {
            y("Context classloader is null.");
        }
        h hVarG = g(classLoaderJ);
        if (hVarG != null) {
            return hVarG;
        }
        if (w()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("[LOOKUP] LogFactory implementation requested for the first time for context classloader ");
            stringBuffer.append(B(classLoaderJ));
            y(stringBuffer.toString());
            z("[LOOKUP] ", classLoaderJ);
        }
        Properties propertiesI = i(classLoaderJ, "commons-logging.properties");
        ClassLoader classLoader = (propertiesI == null || (property = propertiesI.getProperty("use_tccl")) == null || Boolean.valueOf(property).booleanValue()) ? classLoaderJ : f12410c;
        if (w()) {
            y("[LOOKUP] Looking for system property [org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use...");
        }
        try {
            String strS = s("org.apache.commons.logging.LogFactory", null);
            if (strS != null) {
                if (w()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("[LOOKUP] Creating an instance of LogFactory class '");
                    stringBuffer2.append(strS);
                    stringBuffer2.append("' as specified by system property ");
                    stringBuffer2.append("org.apache.commons.logging.LogFactory");
                    y(stringBuffer2.toString());
                }
                hVarG = A(strS, classLoader, classLoaderJ);
            } else if (w()) {
                y("[LOOKUP] No system property [org.apache.commons.logging.LogFactory] defined.");
            }
        } catch (SecurityException e2) {
            if (w()) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: [");
                stringBuffer3.append(D(e2.getMessage()));
                stringBuffer3.append("]. Trying alternative implementations...");
                y(stringBuffer3.toString());
            }
        } catch (RuntimeException e3) {
            if (w()) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[LOOKUP] An exception occurred while trying to create an instance of the custom factory class: [");
                stringBuffer4.append(D(e3.getMessage()));
                stringBuffer4.append("] as specified by a system property.");
                y(stringBuffer4.toString());
            }
            throw e3;
        }
        if (hVarG == null) {
            if (w()) {
                y("[LOOKUP] Looking for a resource file of name [META-INF/services/org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use...");
            }
            try {
                InputStream inputStreamQ = q(classLoaderJ, "META-INF/services/org.apache.commons.logging.LogFactory");
                if (inputStreamQ != null) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStreamQ, "UTF-8"));
                    } catch (UnsupportedEncodingException unused) {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStreamQ));
                    }
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    if (line != null && !BuildConfig.FLAVOR.equals(line)) {
                        if (w()) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("[LOOKUP]  Creating an instance of LogFactory class ");
                            stringBuffer5.append(line);
                            stringBuffer5.append(" as specified by file '");
                            stringBuffer5.append("META-INF/services/org.apache.commons.logging.LogFactory");
                            stringBuffer5.append("' which was present in the path of the context classloader.");
                            y(stringBuffer5.toString());
                        }
                        hVarG = A(line, classLoader, classLoaderJ);
                    }
                } else if (w()) {
                    y("[LOOKUP] No resource file with name 'META-INF/services/org.apache.commons.logging.LogFactory' found.");
                }
            } catch (Exception e4) {
                if (w()) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: [");
                    stringBuffer6.append(D(e4.getMessage()));
                    stringBuffer6.append("]. Trying alternative implementations...");
                    y(stringBuffer6.toString());
                }
            }
        }
        if (hVarG == null) {
            if (propertiesI != null) {
                if (w()) {
                    y("[LOOKUP] Looking in properties file for entry with key 'org.apache.commons.logging.LogFactory' to define the LogFactory subclass to use...");
                }
                String property2 = propertiesI.getProperty("org.apache.commons.logging.LogFactory");
                if (property2 != null) {
                    if (w()) {
                        StringBuffer stringBuffer7 = new StringBuffer();
                        stringBuffer7.append("[LOOKUP] Properties file specifies LogFactory subclass '");
                        stringBuffer7.append(property2);
                        stringBuffer7.append("'");
                        y(stringBuffer7.toString());
                    }
                    hVarG = A(property2, classLoader, classLoaderJ);
                } else if (w()) {
                    y("[LOOKUP] Properties file has no entry specifying LogFactory subclass.");
                }
            } else if (w()) {
                y("[LOOKUP] No properties file available to determine LogFactory subclass from..");
            }
        }
        if (hVarG == null) {
            if (w()) {
                y("[LOOKUP] Loading the default LogFactory implementation 'org.apache.commons.logging.impl.LogFactoryImpl' via the same classloader that loaded this LogFactory class (ie not looking in the context classloader).");
            }
            hVarG = A("org.apache.commons.logging.impl.LogFactoryImpl", f12410c, classLoaderJ);
        }
        if (hVarG != null) {
            b(classLoaderJ, hVarG);
            if (propertiesI != null) {
                Enumeration<?> enumerationPropertyNames = propertiesI.propertyNames();
                while (enumerationPropertyNames.hasMoreElements()) {
                    String str = (String) enumerationPropertyNames.nextElement();
                    hVarG.C(str, propertiesI.getProperty(str));
                }
            }
        }
        return hVarG;
    }

    public static a n(Class cls) throws LogConfigurationException {
        return k().l(cls);
    }

    public static a o(String str) throws LogConfigurationException {
        return k().m(str);
    }

    private static Properties p(URL url) {
        return (Properties) AccessController.doPrivileged(new f(url));
    }

    private static InputStream q(ClassLoader classLoader, String str) {
        return (InputStream) AccessController.doPrivileged(new d(classLoader, str));
    }

    private static Enumeration r(ClassLoader classLoader, String str) {
        return (Enumeration) AccessController.doPrivileged(new e(classLoader, str));
    }

    private static String s(String str, String str2) throws SecurityException {
        return (String) AccessController.doPrivileged(new g(str, str2));
    }

    protected static void t(Throwable th) {
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
    }

    private static boolean u(Class cls) {
        boolean zIsAssignableFrom = false;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    y("[CUSTOM LOG FACTORY] was loaded by the boot classloader");
                } else {
                    z("[CUSTOM LOG FACTORY] ", classLoader);
                    zIsAssignableFrom = Class.forName("org.apache.commons.logging.h", false, classLoader).isAssignableFrom(cls);
                    if (zIsAssignableFrom) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("[CUSTOM LOG FACTORY] ");
                        stringBuffer.append(cls.getName());
                        stringBuffer.append(" implements LogFactory but was loaded by an incompatible classloader.");
                        y(stringBuffer.toString());
                    } else {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("[CUSTOM LOG FACTORY] ");
                        stringBuffer2.append(cls.getName());
                        stringBuffer2.append(" does not implement LogFactory.");
                        y(stringBuffer2.toString());
                    }
                }
            } catch (ClassNotFoundException unused) {
                y("[CUSTOM LOG FACTORY] LogFactory class cannot be loaded by classloader which loaded the custom LogFactory implementation. Is the custom factory in the right classloader?");
            } catch (LinkageError e2) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[CUSTOM LOG FACTORY] LinkageError thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer3.append(e2.getMessage());
                y(stringBuffer3.toString());
            } catch (SecurityException e3) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[CUSTOM LOG FACTORY] SecurityException thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer4.append(e3.getMessage());
                y(stringBuffer4.toString());
            }
        }
        return zIsAssignableFrom;
    }

    private static PrintStream v() {
        try {
            String strS = s("org.apache.commons.logging.diagnostics.dest", null);
            if (strS == null) {
                return null;
            }
            if (strS.equals("STDOUT")) {
                return System.out;
            }
            return strS.equals("STDERR") ? System.err : new PrintStream(new FileOutputStream(strS, true));
        } catch (IOException | SecurityException unused) {
            return null;
        }
    }

    protected static boolean w() {
        return f12408a != null;
    }

    private static void x(Class cls) {
        if (w()) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("[ENV] Extension directories (java.ext.dir): ");
                stringBuffer.append(System.getProperty("java.ext.dir"));
                y(stringBuffer.toString());
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("[ENV] Application classpath (java.class.path): ");
                stringBuffer2.append(System.getProperty("java.class.path"));
                y(stringBuffer2.toString());
            } catch (SecurityException unused) {
                y("[ENV] Security setting prevent interrogation of system classpaths.");
            }
            String name = cls.getName();
            try {
                ClassLoader classLoaderH = h(cls);
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[ENV] Class ");
                stringBuffer3.append(name);
                stringBuffer3.append(" was loaded via classloader ");
                stringBuffer3.append(B(classLoaderH));
                y(stringBuffer3.toString());
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[ENV] Ancestry of classloader which loaded ");
                stringBuffer4.append(name);
                stringBuffer4.append(" is ");
                z(stringBuffer4.toString(), classLoaderH);
            } catch (SecurityException unused2) {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("[ENV] Security forbids determining the classloader for ");
                stringBuffer5.append(name);
                y(stringBuffer5.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(String str) {
        PrintStream printStream = f12408a;
        if (printStream != null) {
            printStream.print(f12409b);
            f12408a.println(str);
            f12408a.flush();
        }
    }

    private static void z(String str, ClassLoader classLoader) {
        if (w()) {
            if (classLoader != null) {
                String string = classLoader.toString();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append(B(classLoader));
                stringBuffer.append(" == '");
                stringBuffer.append(string);
                stringBuffer.append("'");
                y(stringBuffer.toString());
            }
            try {
                ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                if (classLoader != null) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(str);
                    stringBuffer2.append("ClassLoader tree:");
                    StringBuffer stringBuffer3 = new StringBuffer(stringBuffer2.toString());
                    do {
                        stringBuffer3.append(B(classLoader));
                        if (classLoader == systemClassLoader) {
                            stringBuffer3.append(" (SYSTEM) ");
                        }
                        try {
                            classLoader = classLoader.getParent();
                            stringBuffer3.append(" --> ");
                        } catch (SecurityException unused) {
                            stringBuffer3.append(" --> SECRET");
                        }
                    } while (classLoader != null);
                    stringBuffer3.append("BOOT");
                    y(stringBuffer3.toString());
                }
            } catch (SecurityException unused2) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(str);
                stringBuffer4.append("Security forbids determining the system classloader.");
                y(stringBuffer4.toString());
            }
        }
    }

    public abstract void C(String str, Object obj);

    public abstract a l(Class cls) throws LogConfigurationException;

    public abstract a m(String str) throws LogConfigurationException;
}
