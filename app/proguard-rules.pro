# Add project specific ProGuard rules here.

# GameViewModel is instantiated reflectively by androidx.lifecycle's default ViewModel factory
# (there is no custom Factory) — keep every ViewModel subclass's constructor so R8 can't strip
# or rename it out from under that reflection call.
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    <init>(...);
}
