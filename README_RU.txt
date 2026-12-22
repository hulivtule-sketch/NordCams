NORD CAMS — Калуга и Выкса (Android TV)

Что это:
Проект Android-приложения для Android TV / Xiaomi Mi Box. На экране слева список камер,
справа открывается оригинальная публичная страница трансляции. Переключение — кнопками
вверх/вниз и OK на пульте. Кнопка Back возвращает назад по странице.

Как получить APK без Android Studio:
1. Создайте новый пустой репозиторий на GitHub.
2. Распакуйте этот ZIP и загрузите ВСЁ содержимое папки в корень репозитория.
3. Откройте вкладку Actions в GitHub.
4. Выберите "Build Kaluga Vyksa Cams APK".
5. Нажмите Run workflow и дождитесь зелёной галочки.
6. Откройте завершённый запуск → Artifacts → Kaluga-Vyksa-Cams-APK.
7. Скачайте ZIP из Artifacts, распакуйте его. Внутри будет app-debug.apk.
8. Перенесите APK на Xiaomi Mi Box и установите.

ВАЖНО ПРО КАМЕРЫ:
Это каталог найденных публичных страниц, а не гарантия, что каждый поток сейчас работает.
Некоторые источники — агрегаторы/встраиваемые страницы; доступность, геоблокировка,
реклама и поддержка WebView зависят от владельца трансляции. Не включены закрытые
городские системы видеонаблюдения, камеры с авторизацией и частные камеры.
Список источников и названия находятся в MainActivity.kt — можно дополнять.

Найденные источники:
Калуга:
- https://nikatv.ru/ny-captial-online
- https://camrealtime.ru/kaluga-veb-kamery/
- https://termo40.ru/onlajn-translyacziya/
- https://maps1.ru/russia/kaluga_oblast/kaluga
- https://webcam-live.ru/russia/kaluga_oblast/kaluga/kaluga_ul_kirova
- https://webcam-live.ru/russia/kaluga_oblast/kaluga/generala_popova_5

Выкса:
- https://camrealtime.ru/vyksa-veb-kamery/
- https://xn----7sbbswbkfldgw7l.xn--p1ai/viksa.html
- https://xn--80ady2a0c.xn--p1ai/9252-onlayn-translyaciya.html
- https://zagranica.by/camtv/2/1/allpage/vyiksa-nijegorodskaya-oblast-ul-krasnyie-zori-rossiya-vebkamera.html

Заметка:
У агрегаторов часть камер может повторяться или быть неактивной. В открытых источниках
по Выксе обнаружены панорамы города, Иверского сквера, площади и пляжа, а также старые
ссылки на камеры улиц. Для Калуги найдено больше опубликованных точек, но не все имеют
отдельный прямой URL на видеопоток.
