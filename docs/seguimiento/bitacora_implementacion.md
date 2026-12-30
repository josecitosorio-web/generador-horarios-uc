# BITÁCORA DE DESARROLLO - KAIROS V2

## 31/08/2026
### Realizado
- Se hizo la creación de una nueva base de datos llamado kairos_v2 en pgAdmin
- Se hizo el cambio de conexion a la nueva base de datos en application.propoerties
- Creación de la nueva entidad **DOCENTE**
- Creación de la entidad intermediadia **DOCENTECURSO**
- Creación de la relación 1:N de la entidad **DOCENTE** hacia la entidad **DOCENTECURSO**
- Modificación y/o actualización de la entidad **CURSO** en base al nuevo modelo de base de datos (agregación del atributo horas)
- Creación de la realación 1:N de la entidad **CURSO** hacia la entidad **DOCENTECURSO**
- Edicion de la entidad **NRC** en base al nuevo modelo de base de datos
- Verificación de mantenibilidad de las relaciones de la entidad **NRC** con las identidades **CURSO** y **BLOQUE HORARIO**

## 02/09/2026
### Realizado
- Cambio y actualización del adapter de la entidad **NrcAdapter**
- Actualización de la entidad **BloqueHorario** en base al nuevo modelo entidad relacion
- Creación de la nueva entidad **AulaAmbienteEntity** 
- Creación de la relación 1:N de la entidad **AulaAmbiente** con la entidad **BloqueHorario**
- Correción y actualización de las pruebas realizadas al motor de busqueda en base al nuevo constructor de **BloqueHorario**
- Correción del modelo de base de datos
- Creación de la nueva relacion de 1:N de la entidad **Docente** hacia la entidad **Nrc**

## 05/09/2026
### Realizado
- creación del controlador para el campo aula-ambiente
- creación de la interfaz del servicio de aula-ambiente
- creación de la implementacion del servicio de aula-ambiente
- creación del modelo de aula-ambiente
- creación del repository de aula-ambiente
- creación del modelo de docente
- creación de la interfaz del servicio de docente
- creación de la implementación del servicio docente
- creación del controlador para el campo docente
- creación del repository de docente
- creación del adapter de aula-ambiente
- creación del adapter de docente
- creación del test nrc para la verificación de la persistencia de datos en la nueva base de datos
- aprendizaje e implemetnacion del uso de **entityManager.flush();** y **entityManager.clear();**

## 13/09/2026
### Realizado
- creación e implementación del service de Docente
- creación e implementación del service de Aula-Ambiente
- creación del enum Turno en la carpeta docente para el manejo de disponibilidad de docentes
- creación de una tabla auxiliar con el uso de Hibernate para el tema de disponibilidad de los docentes
- creación de la funcionalidad para la carga horario en base a las horas de un docente
- creacion del model de la entidad DocenteCurso
- cración del repository de la entidad Docente Curso

## 14/09/2026
## Realizado
- creacion del service de asignacion en docentecurso con su respectiva validacion de cursos asignados

## 17/09/2026
## Realizado
- creación a medias del método programacionHorasSyllabus en el CursoService
- creación final del método de programacionHorasSyllabus en el CursoService
- creación inicial del service de asignarCursosEspecialidad en el NrcService
- creacíon de las segunda realación reflesiva de nrc a nrc (con el objetivos de que tanto nrc teórico como su practico estén relacionados entre sí)
- replantemiento y reposicionamiento de los service al nivel general por tema de ciclos confusos


# 18/09/2026
## Realizado
- refactorización del método programacionHorasSyllabus en el CursoService

# 21/09/2026
## Realizado
- inclusión de una nueva regla de negocio la cual 1 hora pedagógica equivale a 45 minutos
- creación de nuevo atributo en la entidad NRC para su respectiva comparacion en futuros service

# 15/12/2026
## Realizado
- modificaciones del archivo CursoAdapter para que convierta también tanto las horas prácticas como teóricas
- refactorizacion del metodo programacionHorasSyllabus para que valide en base a las horas pedagogicas tanto practicos como teoricos
- agregamo en el aibuto codigo de AulaAmbienteEntity el unique = True
- se agregó un nuevo metodo de findByCodigo en AulaAmbienteEntityRepository
- se modifico tanto el model, entity y adapter del bloquehorario para que puedan estar en el mismo formato del aula
- se implementa el servicio de BloqueEstaDentroDisponibilidadDocente para validar de que el bloque horario este dentro de la disponibilidad del docente en base a su turno

# 29/12/2026
## Realizado
- 