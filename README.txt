========================================
   نظام طلب البيتزا الذكي
   Smart Pizza Ordering System
========================================

مشروع Java Console Application يطبق أنماط التصميم (Design Patterns)
من كتاب "Gang of Four"

========================================
   أنماط التصميم المستخدمة
========================================

1. Singleton Pattern (Creational):
   - الفئة: RevenueTracker
   - الوظيفة: ضمان وجود نسخة واحدة فقط لتتبع إجمالي المبيعات اليومية

2. Decorator Pattern (Structural):
   - الوظيفة: إضافة الإضافات (Toppings) إلى البيتزا بشكل ديناميكي
   - المكونات:
     * Pizza (Interface)
     * MargheritaPizza (Concrete Component)
     * PizzaDecorator (Abstract Decorator)
     * CheeseTopping, MushroomTopping (Concrete Decorators)

3. Strategy Pattern (Behavioral):
   - الوظيفة: التعامل مع طرق الدفع المختلفة بشكل قابل للتبديل
   - المكونات:
     * PaymentStrategy (Interface)
     * CashPayment, CreditCardPayment (Concrete Strategies)

========================================
   هيكل المشروع
========================================

المشروع يتبع هيكل NetBeans القياسي:

src/
  com/
    pizzasystem/
      Main.java                    - فئة التطبيق الرئيسية
      RevenueTracker.java          - Singleton Pattern
      Pizza.java                   - Component Interface (Decorator)
      MargheritaPizza.java         - Concrete Component (Decorator)
      PizzaDecorator.java          - Abstract Decorator
      CheeseTopping.java           - Concrete Decorator
      MushroomTopping.java         - Concrete Decorator
      PaymentStrategy.java         - Strategy Interface
      CashPayment.java             - Concrete Strategy
      CreditCardPayment.java       - Concrete Strategy

README.txt                         - هذا الملف

========================================
   كيفية تشغيل المشروع
========================================

الطريقة 1: استخدام NetBeans IDE

1. افتح NetBeans IDE
2. اختر File > Open Project
3. اختر مجلد المشروع
4. اضغط Run Project (F6) أو انقر بزر الماوس الأيمن على Main.java واختر Run File

الطريقة 2: استخدام سطر الأوامر (Command Line)

1. افتح Terminal/Command Prompt
2. انتقل إلى مجلد المشروع
3. قم بتجميع المشروع:
   javac -d build/classes src/com/pizzasystem/*.java

4. قم بتشغيل المشروع:
   java -cp build/classes com.pizzasystem.Main

الطريقة 3: استخدام JAR File

1. قم بإنشاء JAR file من NetBeans:
   - انقر بزر الماوس الأيمن على المشروع
   - اختر Clean and Build
   - ابحث عن ملف .jar في مجلد dist/

2. قم بتشغيل JAR:
   java -jar SmartPizzaOrderingSystem.jar

========================================
   كيفية استخدام التطبيق
========================================

1. عند تشغيل التطبيق، سيتم الترحيب بك
2. أدخل "1" لطلب بيتزا أو "0" للخروج
3. إذا اخترت طلب بيتزا:
   - سيتم إنشاء بيتزا Margherita أساسية ($10.0)
   - يمكنك إضافة إضافات:
     * أدخل "1" لإضافة جبن إضافي (+$2.0)
     * أدخل "2" لإضافة مشروم (+$1.5)
     * أدخل "0" عند الانتهاء من الإضافات
4. سيتم عرض ملخص الطلب (الوصف والتكلفة)
5. اختر طريقة الدفع:
   - أدخل "1" للدفع النقدي
   - أدخل "2" للدفع بالبطاقة الائتمانية
6. سيتم تحديث إجمالي المبيعات تلقائياً
7. يمكنك تكرار العملية أو الخروج بإدخال "0"
8. عند الخروج، سيتم عرض تقرير إجمالي المبيعات اليومية

========================================
   متطلبات النظام
========================================

- Java Development Kit (JDK) 8 أو أحدث
- NetBeans IDE (موصى به) أو أي Java IDE
- نظام تشغيل: Windows, Linux, أو macOS

========================================
   معلومات المشروع
========================================

المشروع: Smart Pizza Ordering System
المطور: [اسم الطالب/الفريق]
المادة: Software Design Patterns
التاريخ: 2025

========================================
   ملاحظات مهمة
========================================

- جميع الأنماط مطبقة وفقاً لتعريفات "Gang of Four"
- الكود موثق بالكامل بالتعليقات العربية والإنجليزية
- المشروع جاهز للترجمة والتشغيل مباشرة
- يرجى التأكد من أن جميع الملفات موجودة في المسارات الصحيحة

========================================

