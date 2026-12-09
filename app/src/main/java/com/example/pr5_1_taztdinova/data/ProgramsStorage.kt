package com.example.pr5_1_taztdinova.data

object ProgramsStorage {
    private val list: List<ItProgram> = listOf(
        ItProgram(
            programId = 10,
            title = "Информационные системы и программирование",
            fgosCode = "09.02.07",
            studyTerm = "3 г. 10 мес.",
            degree = "Программист",
            overview = "Обучение созданию прикладного и мобильного ПО, проектированию баз данных, написанию автотестов и поддержке готовых систем.",
            admissionPhone = "+73432104522"
        ),
        ItProgram(
            programId = 20,
            title = "Обеспечение информационной безопасности телекоммуникационных систем",
            fgosCode = "10.02.04",
            studyTerm = "3 г. 10 мес.",
            degree = "Техник по защите информации",
            overview = "Подготовка специалистов по защите каналов связи, настройке межсетевых экранов и выявлению уязвимостей в корпоративных сетях.",
            admissionPhone = "+73432104522"
        ),
        ItProgram(
            programId = 30,
            title = "Сетевое и системное администрирование",
            fgosCode = "09.02.06",
            studyTerm = "3 г. 10 мес.",
            degree = "Сетевой и системный администратор",
            overview = "Построение локальных сетей, настройка маршрутизаторов, виртуализация и обслуживание серверных операционных систем.",
            admissionPhone = "+73432104522"
        ),
        ItProgram(
            programId = 40,
            title = "Компьютерные системы и комплексы",
            fgosCode = "09.02.01",
            studyTerm = "3 г. 10 мес.",
            degree = "Техник по компьютерным системам",
            overview = "Изучение аппаратной архитектуры ПК, схемотехники, микропроцессорных устройств и диагностики электронного оборудования.",
            admissionPhone = "+73432104522"
        ),
        ItProgram(
            programId = 50,
            title = "Информационные системы (по отраслям)",
            fgosCode = "09.02.04",
            studyTerm = "3 г. 10 мес.",
            degree = "Техник по информационным системам",
            overview = "Внедрение и эксплуатация корпоративных информационных систем, настройка отчетности и сопровождение пользователей.",
            admissionPhone = "+73432104522"
        )
    )

    fun getAllPrograms(): List<ItProgram> {
        return list
    }

    fun findProgramById(targetId: Int): ItProgram? {
        return list.firstOrNull { it.programId == targetId }
    }
}
