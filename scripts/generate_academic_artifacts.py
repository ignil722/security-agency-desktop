# Импортирует компоненты для построения диаграмм и учебной документации
from __future__ import annotations

# Импортирует компоненты для построения диаграмм и учебной документации
from pathlib import Path
# Импортирует компоненты для построения диаграмм и учебной документации
from textwrap import dedent

# Импортирует компоненты для построения диаграмм и учебной документации
from PIL import Image, ImageDraw, ImageFont
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.lib import colors
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.lib.enums import TA_CENTER, TA_JUSTIFY, TA_LEFT
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.lib.pagesizes import A4
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.lib.styles import ParagraphStyle, getSampleStyleSheet
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.lib.units import cm
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.pdfbase import pdfmetrics
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.pdfbase.ttfonts import TTFont
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.platypus import Image as RLImage
# Импортирует компоненты для построения диаграмм и учебной документации
from reportlab.platypus import PageBreak, Paragraph, Preformatted, SimpleDocTemplate, Spacer, Table, TableStyle


# Подготавливает ROOT для дальнейшей генерации
ROOT = Path(__file__).resolve().parent.parent
# Подготавливает DOCS_DIR для дальнейшей генерации
DOCS_DIR = ROOT / "docs"
# Подготавливает DIAGRAMS_DIR для дальнейшей генерации
DIAGRAMS_DIR = DOCS_DIR / "diagrams"
# Подготавливает REPORT_DIR для дальнейшей генерации
REPORT_DIR = DOCS_DIR / "report"
# Подготавливает SCREENSHOTS_DIR для дальнейшей генерации
SCREENSHOTS_DIR = DOCS_DIR / "screenshots"
# Подготавливает LOG_FILE для дальнейшей генерации
LOG_FILE = ROOT / "logs" / "security-agency.log"

# Подготавливает ARIAL для дальнейшей генерации
ARIAL = "/System/Library/Fonts/Supplemental/Arial.ttf"
# Подготавливает ARIAL_BOLD для дальнейшей генерации
ARIAL_BOLD = "/System/Library/Fonts/Supplemental/Arial Bold.ttf"
# Подготавливает ARIAL_ITALIC для дальнейшей генерации
ARIAL_ITALIC = "/System/Library/Fonts/Supplemental/Arial Italic.ttf"


# Определяет ensure_dirs для генерации связанных материалов
def ensure_dirs() -> None:
    # Управляет обработкой элементов текущей схемы или документа
    for path in [DOCS_DIR, DIAGRAMS_DIR, REPORT_DIR]:
        # Подготавливает path.mkdir(parents для дальнейшей генерации
        path.mkdir(parents=True, exist_ok=True)


# Определяет register_fonts для генерации связанных материалов
def register_fonts() -> None:
    # Передаёт данные следующему шагу построения схемы или документа
    pdfmetrics.registerFont(TTFont("Arial", ARIAL))
    # Передаёт данные следующему шагу построения схемы или документа
    pdfmetrics.registerFont(TTFont("Arial-Bold", ARIAL_BOLD))
    # Передаёт данные следующему шагу построения схемы или документа
    pdfmetrics.registerFont(TTFont("Arial-Italic", ARIAL_ITALIC))


# Определяет font для генерации связанных материалов
def font(size: int, bold: bool = False, italic: bool = False) -> ImageFont.FreeTypeFont:
    # Управляет обработкой элементов текущей схемы или документа
    if bold:
        # Возвращает результат вспомогательной функции вызывающему коду
        return ImageFont.truetype(ARIAL_BOLD, size)
    # Управляет обработкой элементов текущей схемы или документа
    if italic:
        # Возвращает результат вспомогательной функции вызывающему коду
        return ImageFont.truetype(ARIAL_ITALIC, size)
    # Возвращает результат вспомогательной функции вызывающему коду
    return ImageFont.truetype(ARIAL, size)


# Определяет draw_box для генерации связанных материалов
def draw_box(draw: ImageDraw.ImageDraw, xy, text: str, box_fill: str, outline: str, text_font, text_fill: str = "#1f2937"):
    # Подготавливает x1, y1, x2, y2 для дальнейшей генерации
    x1, y1, x2, y2 = xy
    # Рисует rounded_rectangle в изображении Pillow
    draw.rounded_rectangle(xy, radius=16, fill=box_fill, outline=outline, width=3)
    # Подготавливает lines для дальнейшей генерации
    lines = text.split("\n")
    # Подготавливает line_height для дальнейшей генерации
    line_height = text_font.size + 6
    # Подготавливает total_height для дальнейшей генерации
    total_height = line_height * len(lines)
    # Подготавливает current_y для дальнейшей генерации
    current_y = y1 + ((y2 - y1) - total_height) / 2
    # Управляет обработкой элементов текущей схемы или документа
    for line in lines:
        # Рисует textbbox в изображении Pillow
        bbox = draw.textbbox((0, 0), line, font=text_font)
        # Подготавливает width для дальнейшей генерации
        width = bbox[2] - bbox[0]
        # Подготавливает current_x для дальнейшей генерации
        current_x = x1 + ((x2 - x1) - width) / 2
        # Рисует text в изображении Pillow
        draw.text((current_x, current_y), line, font=text_font, fill=text_fill)
        # Подготавливает current_y + для дальнейшей генерации
        current_y += line_height


# Определяет draw_arrow для генерации связанных материалов
def draw_arrow(draw: ImageDraw.ImageDraw, start, end, fill="#334155", width=4):
    # Рисует line в изображении Pillow
    draw.line([start, end], fill=fill, width=width)
    # Подготавливает x1, y1 для дальнейшей генерации
    x1, y1 = start
    # Подготавливает x2, y2 для дальнейшей генерации
    x2, y2 = end
    # Подготавливает dx для дальнейшей генерации
    dx = x2 - x1
    # Подготавливает dy для дальнейшей генерации
    dy = y2 - y1
    # Управляет обработкой элементов текущей схемы или документа
    if dx == 0 and dy == 0:
        # Передаёт данные следующему шагу построения схемы или документа
        return
    # Подготавливает length для дальнейшей генерации
    length = (dx * dx + dy * dy) ** 0.5
    # Подготавливает ux для дальнейшей генерации
    ux = dx / length
    # Подготавливает uy для дальнейшей генерации
    uy = dy / length
    # Подготавливает arrow_size для дальнейшей генерации
    arrow_size = 14
    # Подготавливает left для дальнейшей генерации
    left = (x2 - arrow_size * ux + 8 * uy, y2 - arrow_size * uy - 8 * ux)
    # Подготавливает right для дальнейшей генерации
    right = (x2 - arrow_size * ux - 8 * uy, y2 - arrow_size * uy + 8 * ux)
    # Рисует polygon в изображении Pillow
    draw.polygon([end, left, right], fill=fill)


# Определяет generate_use_case_diagram для генерации связанных материалов
def generate_use_case_diagram() -> Path:
    # Подготавливает image для дальнейшей генерации
    image = Image.new("RGB", (1800, 1200), "white")
    # Подготавливает draw для дальнейшей генерации
    draw = ImageDraw.Draw(image)

    # Подготавливает title_font для дальнейшей генерации
    title_font = font(40, bold=True)
    # Подготавливает label_font для дальнейшей генерации
    label_font = font(28)
    # Подготавливает actor_font для дальнейшей генерации
    actor_font = font(30, bold=True)

    # Рисует text в изображении Pillow
    draw.text((520, 40), "Диаграмма прецедентов АИС «Охранное агентство»", font=title_font, fill="#0f172a")
    # Рисует rectangle в изображении Pillow
    draw.rectangle((320, 120, 1550, 1080), outline="#2563eb", width=4)
    # Рисует text в изображении Pillow
    draw.text((860, 135), "Система", font=label_font, fill="#1d4ed8")

    # Actor
    # Рисует ellipse в изображении Pillow
    draw.ellipse((70, 250, 170, 350), outline="#1f2937", width=4)
    # Рисует line в изображении Pillow
    draw.line((120, 350, 120, 520), fill="#1f2937", width=4)
    # Рисует line в изображении Pillow
    draw.line((120, 390, 40, 450), fill="#1f2937", width=4)
    # Рисует line в изображении Pillow
    draw.line((120, 390, 200, 450), fill="#1f2937", width=4)
    # Рисует line в изображении Pillow
    draw.line((120, 520, 60, 630), fill="#1f2937", width=4)
    # Рисует line в изображении Pillow
    draw.line((120, 520, 180, 630), fill="#1f2937", width=4)
    # Рисует text в изображении Pillow
    draw.text((30, 660), "Менеджер\nагентства", font=actor_font, fill="#111827")

    # Подготавливает use_cases для дальнейшей генерации
    use_cases = [
        # Передаёт данные следующему шагу построения схемы или документа
        ((470, 220, 860, 340), "Просматривать\nреестр договоров"),
        # Передаёт данные следующему шагу построения схемы или документа
        ((960, 220, 1370, 340), "Управлять\nклиентами"),
        # Передаёт данные следующему шагу построения схемы или документа
        ((470, 410, 860, 530), "Управлять\nохранниками"),
        # Передаёт данные следующему шагу построения схемы или документа
        ((960, 410, 1370, 530), "Управлять\nобъектами"),
        # Передаёт данные следующему шагу построения схемы или документа
        ((470, 610, 860, 730), "Добавлять и\nредактировать договоры"),
        # Передаёт данные следующему шагу построения схемы или документа
        ((960, 610, 1370, 730), "Удалять записи\nи обновлять данные"),
        # Передаёт данные следующему шагу построения схемы или документа
        ((715, 820, 1120, 940), "Переключать язык\nинтерфейса"),
    ]

    # Подготавливает centers для дальнейшей генерации
    centers = []
    # Управляет обработкой элементов текущей схемы или документа
    for bounds, text in use_cases:
        # Передаёт данные следующему шагу построения схемы или документа
        draw_box(draw, bounds, text, "#e0f2fe", "#0284c7", label_font)
        # Подготавливает x1, y1, x2, y2 для дальнейшей генерации
        x1, y1, x2, y2 = bounds
        # Передаёт данные следующему шагу построения схемы или документа
        centers.append(((x1 + x2) / 2, (y1 + y2) / 2))

    # Подготавливает actor_center для дальнейшей генерации
    actor_center = (220, 460)
    # Управляет обработкой элементов текущей схемы или документа
    for center in centers:
        # Передаёт данные следующему шагу построения схемы или документа
        draw_arrow(draw, actor_center, (center[0] - 220, center[1]))

    # Подготавливает path для дальнейшей генерации
    path = DIAGRAMS_DIR / "use-case.png"
    # Передаёт данные следующему шагу построения схемы или документа
    image.save(path)
    # Возвращает результат вспомогательной функции вызывающему коду
    return path


# Определяет generate_logical_model_diagram для генерации связанных материалов
def generate_logical_model_diagram() -> Path:
    # Подготавливает image для дальнейшей генерации
    image = Image.new("RGB", (1900, 1100), "white")
    # Подготавливает draw для дальнейшей генерации
    draw = ImageDraw.Draw(image)
    # Подготавливает title_font для дальнейшей генерации
    title_font = font(42, bold=True)
    # Подготавливает entity_title_font для дальнейшей генерации
    entity_title_font = font(30, bold=True)
    # Подготавливает field_font для дальнейшей генерации
    field_font = font(24)

    # Рисует text в изображении Pillow
    draw.text((620, 40), "Логическая модель данных", font=title_font, fill="#0f172a")

    # Подготавливает entities для дальнейшей генерации
    entities = {
        # Передаёт данные следующему шагу построения схемы или документа
        "Client": (100, 180, 520, 520, ["id", "first_name", "last_name", "phone", "email"]),
        # Передаёт данные следующему шагу построения схемы или документа
        "Guard": (690, 180, 1110, 520, ["id", "first_name", "last_name", "phone", "qualification_rank"]),
        # Передаёт данные следующему шагу построения схемы или документа
        "Facility": (1280, 180, 1700, 520, ["id", "title", "address", "security_level"]),
        # Передаёт данные следующему шагу построения схемы или документа
        "Contract": (690, 650, 1110, 1020, ["id", "client_id", "guard_id", "facility_id", "start_date", "end_date", "monthly_fee", "status"]),
    }

    # Управляет обработкой элементов текущей схемы или документа
    for name, (x1, y1, x2, y2, fields) in entities.items():
        # Рисует rounded_rectangle в изображении Pillow
        draw.rounded_rectangle((x1, y1, x2, y2), radius=18, fill="#f8fafc", outline="#475569", width=3)
        # Рисует rectangle в изображении Pillow
        draw.rectangle((x1, y1, x2, y1 + 60), fill="#dbeafe", outline="#475569", width=3)
        # Рисует text в изображении Pillow
        draw.text((x1 + 18, y1 + 12), name, font=entity_title_font, fill="#1d4ed8")
        # Подготавливает current_y для дальнейшей генерации
        current_y = y1 + 90
        # Управляет обработкой элементов текущей схемы или документа
        for field in fields:
            # Рисует text в изображении Pillow
            draw.text((x1 + 18, current_y), f"• {field}", font=field_font, fill="#1f2937")
            # Подготавливает current_y + для дальнейшей генерации
            current_y += 40

    # Передаёт данные следующему шагу построения схемы или документа
    draw_arrow(draw, (310, 520), (790, 650))
    # Передаёт данные следующему шагу построения схемы или документа
    draw_arrow(draw, (900, 520), (900, 650))
    # Передаёт данные следующему шагу построения схемы или документа
    draw_arrow(draw, (1490, 520), (1010, 650))
    # Рисует text в изображении Pillow
    draw.text((470, 575), "1 : N", font=field_font, fill="#0f172a")
    # Рисует text в изображении Pillow
    draw.text((930, 575), "1 : N", font=field_font, fill="#0f172a")
    # Рисует text в изображении Pillow
    draw.text((1170, 575), "1 : N", font=field_font, fill="#0f172a")

    # Подготавливает path для дальнейшей генерации
    path = DIAGRAMS_DIR / "logical-model.png"
    # Передаёт данные следующему шагу построения схемы или документа
    image.save(path)
    # Возвращает результат вспомогательной функции вызывающему коду
    return path


# Определяет generate_physical_model_diagram для генерации связанных материалов
def generate_physical_model_diagram() -> Path:
    # Подготавливает image для дальнейшей генерации
    image = Image.new("RGB", (1900, 1180), "white")
    # Подготавливает draw для дальнейшей генерации
    draw = ImageDraw.Draw(image)
    # Подготавливает title_font для дальнейшей генерации
    title_font = font(42, bold=True)
    # Подготавливает table_font для дальнейшей генерации
    table_font = font(28, bold=True)
    # Подготавливает field_font для дальнейшей генерации
    field_font = font(22)

    # Рисует text в изображении Pillow
    draw.text((640, 40), "Физическая модель базы данных", font=title_font, fill="#0f172a")

    # Подготавливает tables для дальнейшей генерации
    tables = {
        # Передаёт данные следующему шагу построения схемы или документа
        "client": (80, 180, 560, 590, [
            # Передаёт данные следующему шагу построения схемы или документа
            "id BIGINT PK",
            # Передаёт данные следующему шагу построения схемы или документа
            "first_name VARCHAR(100) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "last_name VARCHAR(100) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "phone VARCHAR(20) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "email VARCHAR(150) NOT NULL UNIQUE",
        ]),
        # Передаёт данные следующему шагу построения схемы или документа
        "security_guard": (710, 180, 1230, 630, [
            # Передаёт данные следующему шагу построения схемы или документа
            "id BIGINT PK",
            # Передаёт данные следующему шагу построения схемы или документа
            "first_name VARCHAR(100) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "last_name VARCHAR(100) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "phone VARCHAR(20) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "qualification_rank VARCHAR(50) NOT NULL",
        ]),
        # Передаёт данные следующему шагу построения схемы или документа
        "facility": (1360, 180, 1820, 590, [
            # Передаёт данные следующему шагу построения схемы или документа
            "id BIGINT PK",
            # Передаёт данные следующему шагу построения схемы или документа
            "title VARCHAR(150) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "address VARCHAR(255) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "security_level VARCHAR(50) NOT NULL",
        ]),
        # Передаёт данные следующему шагу построения схемы или документа
        "contract": (590, 720, 1310, 1120, [
            # Передаёт данные следующему шагу построения схемы или документа
            "id BIGINT PK",
            # Передаёт данные следующему шагу построения схемы или документа
            "client_id BIGINT FK -> client.id",
            # Передаёт данные следующему шагу построения схемы или документа
            "guard_id BIGINT FK -> security_guard.id",
            # Передаёт данные следующему шагу построения схемы или документа
            "facility_id BIGINT FK -> facility.id",
            # Передаёт данные следующему шагу построения схемы или документа
            "start_date DATE NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "end_date DATE",
            # Передаёт данные следующему шагу построения схемы или документа
            "monthly_fee DECIMAL(12,2) NOT NULL",
            # Передаёт данные следующему шагу построения схемы или документа
            "status VARCHAR(50) NOT NULL",
        ]),
    }

    # Управляет обработкой элементов текущей схемы или документа
    for name, (x1, y1, x2, y2, fields) in tables.items():
        # Рисует rounded_rectangle в изображении Pillow
        draw.rounded_rectangle((x1, y1, x2, y2), radius=18, fill="#fefce8", outline="#b45309", width=3)
        # Рисует rectangle в изображении Pillow
        draw.rectangle((x1, y1, x2, y1 + 62), fill="#fde68a", outline="#b45309", width=3)
        # Рисует text в изображении Pillow
        draw.text((x1 + 18, y1 + 12), name, font=table_font, fill="#92400e")
        # Подготавливает current_y для дальнейшей генерации
        current_y = y1 + 94
        # Управляет обработкой элементов текущей схемы или документа
        for field in fields:
            # Рисует text в изображении Pillow
            draw.text((x1 + 18, current_y), field, font=field_font, fill="#1f2937")
            # Подготавливает current_y + для дальнейшей генерации
            current_y += 38

    # Подготавливает draw_arrow(draw, (320, 590), (760, 720), fill для дальнейшей генерации
    draw_arrow(draw, (320, 590), (760, 720), fill="#7c3aed")
    # Подготавливает draw_arrow(draw, (970, 630), (950, 720), fill для дальнейшей генерации
    draw_arrow(draw, (970, 630), (950, 720), fill="#7c3aed")
    # Подготавливает draw_arrow(draw, (1590, 590), (1110, 720), fill для дальнейшей генерации
    draw_arrow(draw, (1590, 590), (1110, 720), fill="#7c3aed")

    # Подготавливает path для дальнейшей генерации
    path = DIAGRAMS_DIR / "physical-model.png"
    # Передаёт данные следующему шагу построения схемы или документа
    image.save(path)
    # Возвращает результат вспомогательной функции вызывающему коду
    return path


# Определяет write_text_docs для генерации связанных материалов
def write_text_docs() -> None:
    # Подготавливает analysis_md для дальнейшей генерации
    analysis_md = dedent(
        # Многострочный шаблон документа: каждая строка входит в текст Markdown, код или разметку без изменений
        """
        # Анализ предметной области

        Предметная область «Охранное агентство» описывает деятельность организации, которая предоставляет клиентам услуги физической охраны объектов. В рамках учебного проекта автоматизируются учет клиентов, охранников, охраняемых объектов и заключенных договоров.

        ## Основные сущности

        - `Client` — заказчик охранных услуг.
        - `Guard` — сотрудник агентства, назначаемый на объект.
        - `Facility` — охраняемый объект с адресом и уровнем безопасности.
        - `Contract` — договор, связывающий клиента, охранника и объект.

        ## Функциональные требования

        - Просмотр списка договоров в табличной форме.
        - Добавление, редактирование и удаление клиентов.
        - Добавление, редактирование и удаление охранников.
        - Добавление, редактирование и удаление объектов охраны.
        - Добавление, редактирование и удаление договоров.
        - Отображение объединенных данных договора через `INNER JOIN`.
        - Поддержка русского и английского языков интерфейса.
        - Логирование действий и ошибок.

        ## Нефункциональные требования

        - Кроссплатформенность за счет Java 17+ и JavaFX.
        - Работа с БД через JDBC и SQL без ORM.
        - Хранение конфигурации и SQL-запросов в `properties`-файлах.
        - Наличие JavaDoc для моделей и DAO-слоя.
        - Хранение структуры БД в 3НФ.
        """
    # Передаёт данные следующему шагу построения схемы или документа
    ).strip() + "\n"

    # Подготавливает package_md для дальнейшей генерации
    package_md = dedent(
        # Многострочный шаблон документа: каждая строка входит в текст Markdown, код или разметку без изменений
        """
        # Структура пакетов

        - `com.securityagency.app` — классы запуска приложения и экспортера скриншотов.
        - `com.securityagency.controller` — контроллеры главного окна, вкладок и диалоговых форм.
        - `com.securityagency.dao` — DAO-интерфейсы.
        - `com.securityagency.dao.impl` — JDBC-реализации DAO.
        - `com.securityagency.dto` — DTO для объединенных данных.
        - `com.securityagency.model` — POJO-модели предметной области.
        - `com.securityagency.util` — утилиты работы с БД, локализацией, окнами и сообщениями.

        ## Ресурсы

        - `src/main/resources/com/securityagency/view` — FXML-файлы интерфейса.
        - `src/main/resources/db` — SQL-скрипты создания и наполнения БД.
        - `src/main/resources/main_ru.properties`, `main_en.properties` — файлы локализации.
        - `src/main/resources/config.properties` — конфигурация подключения к БД.
        - `src/main/resources/statements.properties` — SQL-запросы DAO-слоя.
        - `src/main/resources/logback.xml` — конфигурация логирования.
        """
    # Передаёт данные следующему шагу построения схемы или документа
    ).strip() + "\n"

    # Подготавливает user_guide_md для дальнейшей генерации
    user_guide_md = dedent(
        # Многострочный шаблон документа: каждая строка входит в текст Markdown, код или разметку без изменений
        """
        # Руководство пользователя

        1. Запустить приложение командой `mvn javafx:run` или из IDE через `Launcher`.
        2. После запуска откроется главное окно с вкладками `Договоры`, `Клиенты`, `Охранники`, `Объекты`.
        3. Для добавления записи нажать `Добавить`, заполнить форму и нажать `Сохранить`.
        4. Для редактирования записи выбрать строку в таблице, нажать `Изменить`, затем сохранить изменения.
        5. Для удаления записи выбрать строку и нажать `Удалить`.
        6. Для перечитывания данных из БД нажать `Обновить`.
        7. Для переключения языка интерфейса выбрать значение в выпадающем списке `Язык интерфейса`.

        ## Скриншоты

        - Главное окно: `docs/screenshots/main-window.png`
        - Форма клиента: `docs/screenshots/client-form.png`
        - Форма охранника: `docs/screenshots/guard-form.png`
        - Форма объекта: `docs/screenshots/facility-form.png`
        - Форма договора: `docs/screenshots/contract-form.png`
        """
    # Передаёт данные следующему шагу построения схемы или документа
    ).strip() + "\n"

    # Подготавливает checklist_md для дальнейшей генерации
    checklist_md = dedent(
        # Многострочный шаблон документа: каждая строка входит в текст Markdown, код или разметку без изменений
        """
        # Контроль выполнения методических требований

        - Слой представления реализован на JavaFX и наборе FXML-файлов.
        - Слой моделей содержит POJO-классы `Client`, `Guard`, `Facility`, `Contract`.
        - DAO-слой реализован через интерфейс `Dao<T, ID>` и JDBC-классы.
        - SQL-запросы вынесены в `statements.properties`.
        - Параметры подключения вынесены в `config.properties`.
        - Метод `save` в DAO использует `PreparedStatement` и `getGeneratedKeys()`.
        - Реализован `INNER JOIN` для списка договоров с отображением связанных сущностей.
        - Приложение поддерживает русский и английский языки.
        - Настроено логирование через SLF4J + Logback.
        - Присутствуют тестовые данные и SQL-скрипты создания БД.
        - Подготовлены диаграммы прецедентов, логическая и физическая модели.
        - Сгенерированы скриншоты форм и PDF-отчет.
        - Реализованы интеграционные тесты DAO-слоя.
        """
    # Передаёт данные следующему шагу построения схемы или документа
    ).strip() + "\n"

    # Подготавливает repository_link для дальнейшей генерации
    repository_link = dedent(
        # Многострочный шаблон документа: каждая строка входит в текст Markdown, код или разметку без изменений
        """
        Для полного соответствия методичке остается опубликовать локальный проект в публичный Git-репозиторий и вставить URL в отчет.
        Все остальные материалы для публикации уже подготовлены локально.
        """
    # Передаёт данные следующему шагу построения схемы или документа
    ).strip() + "\n"

    # Подготавливает (DOCS_DIR / "analysis.md").write_text(analysis_md, encoding для дальнейшей генерации
    (DOCS_DIR / "analysis.md").write_text(analysis_md, encoding="utf-8")
    # Подготавливает (DOCS_DIR / "package-structure.md").write_text(package_md, encoding для дальнейшей генерации
    (DOCS_DIR / "package-structure.md").write_text(package_md, encoding="utf-8")
    # Подготавливает (DOCS_DIR / "user-guide.md").write_text(user_guide_md, encoding для дальнейшей генерации
    (DOCS_DIR / "user-guide.md").write_text(user_guide_md, encoding="utf-8")
    # Подготавливает (DOCS_DIR / "checklist.md").write_text(checklist_md, encoding для дальнейшей генерации
    (DOCS_DIR / "checklist.md").write_text(checklist_md, encoding="utf-8")
    # Подготавливает (DOCS_DIR / "repository-link.txt").write_text(repository_link, encoding для дальнейшей генерации
    (DOCS_DIR / "repository-link.txt").write_text(repository_link, encoding="utf-8")


# Определяет read_log_excerpt для генерации связанных материалов
def read_log_excerpt() -> str:
    # Управляет обработкой элементов текущей схемы или документа
    if not LOG_FILE.exists():
        # Возвращает результат вспомогательной функции вызывающему коду
        return "Лог-файл еще не сформирован."
    # Подготавливает lines для дальнейшей генерации
    lines = LOG_FILE.read_text(encoding="utf-8", errors="ignore").splitlines()
    # Подготавливает excerpt для дальнейшей генерации
    excerpt = "\n".join(lines[-25:]) if lines else "Лог-файл пуст."
    # Возвращает результат вспомогательной функции вызывающему коду
    return excerpt


# Определяет build_report для генерации связанных материалов
def build_report(use_case_path: Path, logical_model_path: Path, physical_model_path: Path) -> None:
    # Подготавливает report_path для дальнейшей генерации
    report_path = REPORT_DIR / "security-agency-control-work.pdf"
    # Подготавливает doc для дальнейшей генерации
    doc = SimpleDocTemplate(
        # Передаёт данные следующему шагу построения схемы или документа
        str(report_path),
        # Подготавливает pagesize для дальнейшей генерации
        pagesize=A4,
        # Подготавливает leftMargin для дальнейшей генерации
        leftMargin=2 * cm,
        # Подготавливает rightMargin для дальнейшей генерации
        rightMargin=2 * cm,
        # Подготавливает topMargin для дальнейшей генерации
        topMargin=2 * cm,
        # Подготавливает bottomMargin для дальнейшей генерации
        bottomMargin=2 * cm,
    )

    # Подготавливает styles для дальнейшей генерации
    styles = getSampleStyleSheet()
    # Передаёт данные следующему шагу построения схемы или документа
    styles.add(ParagraphStyle(
        # Подготавливает name для дальнейшей генерации
        name="TitleArial",
        # Подготавливает fontName для дальнейшей генерации
        fontName="Arial-Bold",
        # Подготавливает fontSize для дальнейшей генерации
        fontSize=18,
        # Подготавливает leading для дальнейшей генерации
        leading=22,
        # Подготавливает alignment для дальнейшей генерации
        alignment=TA_CENTER,
        # Подготавливает spaceAfter для дальнейшей генерации
        spaceAfter=14,
    ))
    # Передаёт данные следующему шагу построения схемы или документа
    styles.add(ParagraphStyle(
        # Подготавливает name для дальнейшей генерации
        name="HeadingArial",
        # Подготавливает fontName для дальнейшей генерации
        fontName="Arial-Bold",
        # Подготавливает fontSize для дальнейшей генерации
        fontSize=14,
        # Подготавливает leading для дальнейшей генерации
        leading=18,
        # Подготавливает textColor для дальнейшей генерации
        textColor=colors.HexColor("#0f172a"),
        # Подготавливает spaceBefore для дальнейшей генерации
        spaceBefore=10,
        # Подготавливает spaceAfter для дальнейшей генерации
        spaceAfter=8,
    ))
    # Передаёт данные следующему шагу построения схемы или документа
    styles.add(ParagraphStyle(
        # Подготавливает name для дальнейшей генерации
        name="BodyArial",
        # Подготавливает fontName для дальнейшей генерации
        fontName="Arial",
        # Подготавливает fontSize для дальнейшей генерации
        fontSize=11,
        # Подготавливает leading для дальнейшей генерации
        leading=16,
        # Подготавливает alignment для дальнейшей генерации
        alignment=TA_JUSTIFY,
        # Подготавливает spaceAfter для дальнейшей генерации
        spaceAfter=8,
    ))
    # Передаёт данные следующему шагу построения схемы или документа
    styles.add(ParagraphStyle(
        # Подготавливает name для дальнейшей генерации
        name="ListArial",
        # Подготавливает fontName для дальнейшей генерации
        fontName="Arial",
        # Подготавливает fontSize для дальнейшей генерации
        fontSize=11,
        # Подготавливает leading для дальнейшей генерации
        leading=15,
        # Подготавливает leftIndent для дальнейшей генерации
        leftIndent=16,
        # Подготавливает bulletIndent для дальнейшей генерации
        bulletIndent=8,
        # Подготавливает spaceAfter для дальнейшей генерации
        spaceAfter=6,
    ))
    # Передаёт данные следующему шагу построения схемы или документа
    styles.add(ParagraphStyle(
        # Подготавливает name для дальнейшей генерации
        name="SmallArial",
        # Подготавливает fontName для дальнейшей генерации
        fontName="Arial",
        # Подготавливает fontSize для дальнейшей генерации
        fontSize=9,
        # Подготавливает leading для дальнейшей генерации
        leading=12,
        # Подготавливает alignment для дальнейшей генерации
        alignment=TA_LEFT,
    ))

    # Подготавливает story для дальнейшей генерации
    story = []
    # Передаёт данные следующему шагу построения схемы или документа
    story.extend([
        # Добавляет элемент оформления в PDF через ReportLab
        Spacer(1, 1.2 * cm),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Министерство науки и высшего образования Российской Федерации", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Муромский институт (филиал) ВлГУ", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Spacer(1, 1.0 * cm),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Контрольная работа по дисциплине", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("«Разработка кроссплатформенных приложений»", styles["TitleArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Spacer(1, 0.7 * cm),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Вариант 1: «Охранное агентство»", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Тема: разработка автоматизированной информационной системы на Java 17 + JavaFX с использованием JDBC, DAO, логирования и интернационализации.", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Spacer(1, 8 * cm),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Студент: ____________________", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Группа: ____________________", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Преподаватель: доцент каф. ПИн Кульков Я.Ю.", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Spacer(1, 3 * cm),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Муром, 2026", styles["BodyArial"]),
        # Передаёт данные следующему шагу построения схемы или документа
        PageBreak(),
    ])

    # Передаёт данные следующему шагу построения схемы или документа
    story.extend([
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("1. Описание варианта задания", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Разрабатываемая АИС предназначена для автоматизации учета клиентов, охранников, охраняемых объектов и договоров охранного агентства. Пользователь системы получает возможность централизованно вести справочники, заключать договоры и просматривать объединенную информацию по связям между сущностями.", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("2. Анализ предметной области и функциональные требования", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Предметная область охранного агентства включает взаимодействие между заказчиком услуг, сотрудником охраны, охраняемым объектом и заключенным договором. Один клиент может иметь несколько договоров, один охранник может обслуживать разные договоры, а один объект может фигурировать в нескольких контрактах в разные периоды времени.", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Функциональные требования:", styles["BodyArial"]),
    ])

    # Подготавливает functional_requirements для дальнейшей генерации
    functional_requirements = [
        # Передаёт данные следующему шагу построения схемы или документа
        "просмотр реестра договоров в табличной форме;",
        # Передаёт данные следующему шагу построения схемы или документа
        "операции CRUD для клиентов, охранников, объектов и договоров;",
        # Передаёт данные следующему шагу построения схемы или документа
        "отображение объединенных данных через SQL INNER JOIN;",
        # Передаёт данные следующему шагу построения схемы или документа
        "смена локали интерфейса между русским и английским языками;",
        # Передаёт данные следующему шагу построения схемы или документа
        "диагностика действий приложения через лог-файл;",
        # Передаёт данные следующему шагу построения схемы или документа
        "подготовка тестовых данных и интеграционных тестов DAO-слоя.",
    ]
    # Управляет обработкой элементов текущей схемы или документа
    for item in functional_requirements:
        # Добавляет элемент оформления в PDF через ReportLab
        story.append(Paragraph(item, styles["ListArial"], bulletText="•"))

    # Передаёт данные следующему шагу построения схемы или документа
    story.extend([
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("3. Диаграмма прецедентов, логическая и физическая модели", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("На рисунках ниже приведены основные артефакты проектирования, подготовленные для варианта «Охранное агентство».", styles["BodyArial"]),
    ])

    # Управляет обработкой элементов текущей схемы или документа
    for image_path, width in [
        # Передаёт данные следующему шагу построения схемы или документа
        (use_case_path, 16.2 * cm),
        # Передаёт данные следующему шагу построения схемы или документа
        (logical_model_path, 16.5 * cm),
        # Передаёт данные следующему шагу построения схемы или документа
        (physical_model_path, 16.5 * cm),
    # Передаёт данные следующему шагу построения схемы или документа
    ]:
        # Подготавливает story.append(RLImage(str(image_path), width для дальнейшей генерации
        story.append(RLImage(str(image_path), width=width, height=width * 0.62))
        # Добавляет элемент оформления в PDF через ReportLab
        story.append(Spacer(1, 0.3 * cm))

    # Передаёт данные следующему шагу построения схемы или документа
    story.extend([
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("4. Описание структуры пакетов", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Архитектура проекта разделена на слои `app`, `controller`, `dao`, `dao.impl`, `dto`, `model`, `util`, что соответствует методическим указаниям о независимости уровней. Представление построено на FXML-файлах, а SQL и настройки вынесены в ресурсы.", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("5. Руководство пользователя", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Пользователь запускает приложение и работает с четырьмя вкладками: договоры, клиенты, охранники и объекты. Каждая вкладка содержит таблицу и набор кнопок для добавления, изменения, удаления и обновления данных.", styles["BodyArial"]),
    ])

    # Подготавливает screenshot_rows для дальнейшей генерации
    screenshot_rows = [
        # Подготавливает [RLImage(str(SCREENSHOTS_DIR / "main-window.png"), width для дальнейшей генерации
        [RLImage(str(SCREENSHOTS_DIR / "main-window.png"), width=7.6 * cm, height=4.5 * cm),
         # Подготавливает RLImage(str(SCREENSHOTS_DIR / "client-form.png"), width для дальнейшей генерации
         RLImage(str(SCREENSHOTS_DIR / "client-form.png"), width=7.6 * cm, height=4.0 * cm)],
        # Подготавливает [RLImage(str(SCREENSHOTS_DIR / "guard-form.png"), width для дальнейшей генерации
        [RLImage(str(SCREENSHOTS_DIR / "guard-form.png"), width=7.6 * cm, height=4.0 * cm),
         # Подготавливает RLImage(str(SCREENSHOTS_DIR / "facility-form.png"), width для дальнейшей генерации
         RLImage(str(SCREENSHOTS_DIR / "facility-form.png"), width=7.6 * cm, height=4.0 * cm)],
        # Подготавливает [RLImage(str(SCREENSHOTS_DIR / "contract-form.png"), width для дальнейшей генерации
        [RLImage(str(SCREENSHOTS_DIR / "contract-form.png"), width=7.6 * cm, height=4.9 * cm), ""],
    ]
    # Добавляет элемент оформления в PDF через ReportLab
    table = Table(screenshot_rows, colWidths=[8.0 * cm, 8.0 * cm])
    # Передаёт данные следующему шагу построения схемы или документа
    table.setStyle(TableStyle([
        # Передаёт данные следующему шагу построения схемы или документа
        ("VALIGN", (0, 0), (-1, -1), "TOP"),
        # Передаёт данные следующему шагу построения схемы или документа
        ("LEFTPADDING", (0, 0), (-1, -1), 4),
        # Передаёт данные следующему шагу построения схемы или документа
        ("RIGHTPADDING", (0, 0), (-1, -1), 4),
        # Передаёт данные следующему шагу построения схемы или документа
        ("TOPPADDING", (0, 0), (-1, -1), 4),
        # Передаёт данные следующему шагу построения схемы или документа
        ("BOTTOMPADDING", (0, 0), (-1, -1), 4),
    ]))
    # Передаёт данные следующему шагу построения схемы или документа
    story.append(table)
    # Добавляет элемент оформления в PDF через ReportLab
    story.append(Spacer(1, 0.4 * cm))

    # Передаёт данные следующему шагу построения схемы или документа
    story.extend([
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("6. Содержимое файла лога после тестирования приложения", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("В процессе тестирования были выполнены загрузка стартовых данных, CRUD-операции DAO и запуск JavaFX-интерфейса. Фрагмент актуального лог-файла приведен ниже.", styles["BodyArial"]),
        # Передаёт данные следующему шагу построения схемы или документа
        Preformatted(read_log_excerpt(), ParagraphStyle(
            # Подготавливает name для дальнейшей генерации
            name="LogArial",
            # Подготавливает fontName для дальнейшей генерации
            fontName="Arial",
            # Подготавливает fontSize для дальнейшей генерации
            fontSize=8.5,
            # Подготавливает leading для дальнейшей генерации
            leading=10.5,
            # Подготавливает textColor для дальнейшей генерации
            textColor=colors.HexColor("#111827"),
            # Подготавливает backColor для дальнейшей генерации
            backColor=colors.HexColor("#f8fafc"),
            # Подготавливает borderPadding для дальнейшей генерации
            borderPadding=6,
            # Подготавливает borderWidth для дальнейшей генерации
            borderWidth=0.5,
            # Подготавливает borderColor для дальнейшей генерации
            borderColor=colors.HexColor("#cbd5e1"),
        )),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("7. Итоги проверки и тестирования", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Проект успешно компилируется, запускается на JavaFX, содержит тестовую БД, выполняет `INNER JOIN`-запросы и проходит интеграционные тесты DAO-слоя. Все обязательные программные и документальные артефакты локально подготовлены.", styles["BodyArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("8. Репозиторий проекта", styles["HeadingArial"]),
        # Добавляет элемент оформления в PDF через ReportLab
        Paragraph("Для полного соответствия последнему пункту методички необходимо опубликовать локальную папку проекта в публичном Git-репозитории и вставить полученную ссылку в отчет. Все остальные материалы уже находятся в рабочем каталоге проекта.", styles["BodyArial"]),
    ])

    # Передаёт данные следующему шагу построения схемы или документа
    doc.build(story)


# Определяет main для генерации связанных материалов
def main() -> None:
    # Передаёт данные следующему шагу построения схемы или документа
    ensure_dirs()
    # Передаёт данные следующему шагу построения схемы или документа
    register_fonts()
    # Подготавливает use_case_path для дальнейшей генерации
    use_case_path = generate_use_case_diagram()
    # Подготавливает logical_model_path для дальнейшей генерации
    logical_model_path = generate_logical_model_diagram()
    # Подготавливает physical_model_path для дальнейшей генерации
    physical_model_path = generate_physical_model_diagram()
    # Передаёт данные следующему шагу построения схемы или документа
    write_text_docs()
    # Передаёт данные следующему шагу построения схемы или документа
    build_report(use_case_path, logical_model_path, physical_model_path)


# Управляет обработкой элементов текущей схемы или документа
if __name__ == "__main__":
    # Передаёт данные следующему шагу построения схемы или документа
    main()
