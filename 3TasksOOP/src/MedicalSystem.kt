import java.time.LocalDateTime

data class Patient(val name: String, val medicalCard: MutableList<String> = mutableListOf()) {
    fun addRecord(record: String) {
        medicalCard.add(record)
    }

    fun showHistory() {
        println("История пациента $name:")
        medicalCard.forEach { println(" - $it") }
    }
}

data class Doctor(val name: String, val specialization: String) {
    private val schedule = mutableMapOf<LocalDateTime, Boolean>()

    fun isAvailable(time: LocalDateTime): Boolean = schedule[time] != true

    fun addAppointment(time: LocalDateTime) {
        schedule[time] = true
    }

    fun cancelAppointment(time: LocalDateTime) {
        schedule[time] = false
    }
}

data class Appointment(
    val patient: Patient,
    val doctor: Doctor,
    val dateTime: LocalDateTime,
    var status: String = "Запланировано"
)

class AppointmentSystem {
    private val appointments = mutableListOf<Appointment>()

    fun makeAppointment(patient: Patient, doctor: Doctor, time: LocalDateTime): Appointment? {
        return if (doctor.isAvailable(time)) {
            doctor.addAppointment(time)
            val appointment = Appointment(patient, doctor, time)
            appointments.add(appointment)
            println("✅ Запись создана: ${patient.name} к ${doctor.name} на $time")
            appointment
        } else {
            println("❌ Время $time уже занято у ${doctor.name}")
            null
        }
    }

    fun cancelAppointment(appointment: Appointment) {
        appointment.doctor.cancelAppointment(appointment.dateTime)
        appointment.status = "Отменено"
        println("⚠️ Запись отменена: ${appointment.patient.name} у ${appointment.doctor.name}")
    }

    fun showPatientHistory(patient: Patient) {
        val history = appointments.filter { it.patient == patient }
        println("История записей пациента ${patient.name}:")
        history.forEach { println("${it.dateTime} — ${it.doctor.name} (${it.status})") }
    }
}

fun main() {
    val patient = Patient("Андрей Петров")
    val doctor = Doctor("Доктор Смирнов", "Терапевт")
    val system = AppointmentSystem()

    val time1 = LocalDateTime.of(2025, 10, 12, 15, 0)
    val time2 = LocalDateTime.of(2025, 10, 12, 17, 30)

    val app1 = system.makeAppointment(patient, doctor, time1)
    val app2 = system.makeAppointment(patient, doctor, time1) // занято
    val app3 = system.makeAppointment(patient, doctor, time2)

    if (app1 != null) system.cancelAppointment(app1)
    system.showPatientHistory(patient)
}
