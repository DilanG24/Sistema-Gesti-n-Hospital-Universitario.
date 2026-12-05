package utp.Ac.Pa.sistema;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import utp.Ac.Pa.sistema.domain.Administrador;
import utp.Ac.Pa.sistema.domain.Cita;
import utp.Ac.Pa.sistema.domain.Departamento;
import utp.Ac.Pa.sistema.domain.Especialidad;
import utp.Ac.Pa.sistema.domain.Farmacia;
import utp.Ac.Pa.sistema.domain.GestionPacientes;
import utp.Ac.Pa.sistema.domain.GestionMedicos;
import utp.Ac.Pa.sistema.domain.GestionCitas;
import utp.Ac.Pa.sistema.domain.Inventario;
import utp.Ac.Pa.sistema.domain.Medico;
import utp.Ac.Pa.sistema.domain.Medicamento;
import utp.Ac.Pa.sistema.domain.Paciente;


public class App {
    private static final Color NAVY = new Color(20, 45, 75);
    private static final Color BLUE = new Color(37, 99, 165);
    private static final Color BG = new Color(243, 247, 251);
    private static final Color TEXT = new Color(39, 55, 73);
    private static final Color MUTED = new Color(112, 128, 144);
    private static final Color WHITE = Color.WHITE;

    private static GestionPacientes gestionPacientes;
    private static GestionMedicos gestionMedicos;
    private static GestionCitas gestionCitas;
    private static Administrador administrador;
    private static Farmacia farmacia;
    private static Inventario inventario;
    private static JFrame frame;
    private static JPanel content;
    private static JLabel pageTitle;

    public static void main(String[] args) {
        inicializarDatos();
        SwingUtilities.invokeLater(App::crearInterfaz);
    }

    private static void inicializarDatos() {
        Departamento salud = new Departamento(1, "Departamento de Salud",
                "Atencion medica para estudiantes y personal");
        Especialidad general = new Especialidad(1, "Medicina General", "Atencion general");
        Especialidad pediatria = new Especialidad(2, "Pediatria", "Atencion infantil");
        Especialidad cardiologia = new Especialidad(3, "Cardiologia", "Atencion del corazon");
        Especialidad dermatologia = new Especialidad(4, "Dermatologia", "Atencion de la piel");
        Especialidad odontologia = new Especialidad(5, "Odontologia", "Atencion dental");

        gestionPacientes = new GestionPacientes();
        gestionMedicos = new GestionMedicos();
        gestionCitas = new GestionCitas();
        gestionMedicos.registrarMedico(new Medico(1, "Jafeth", "Zhong", general, salud));
        gestionMedicos.registrarMedico(new Medico(2, "Willie", "Guevara", pediatria, salud));
        gestionMedicos.registrarMedico(new Medico(3, "Jasson", "Kirk", cardiologia, salud));
        gestionMedicos.registrarMedico(new Medico(4, "Kanye", "West", dermatologia, salud));
        gestionMedicos.registrarMedico(new Medico(5, "Mister", "Beast", odontologia, salud));

        farmacia = new Farmacia(1, "Farmacia UTP", "Departamento de Salud");
        inventario = new Inventario(1, farmacia);
        farmacia.asignarInventario(inventario);
        inventario.agregarMedicamento(new Medicamento(1, "Paracetamol", "Analgesico", 60));
        inventario.agregarMedicamento(new Medicamento(2, "Ibuprofeno", "Antiinflamatorio", 40));
        inventario.agregarMedicamento(new Medicamento(3, "Loratadina", "Antihistaminico", 30));
        inventario.agregarMedicamento(new Medicamento(4, "Omeprazol", "Protector gastrico", 25));
        inventario.agregarMedicamento(new Medicamento(5, "Amoxicilina", "Antibiotico", 35));
        inventario.agregarMedicamento(new Medicamento(6, "Suero oral", "Solucion de rehidratacion", 50));
        inventario.agregarMedicamento(new Medicamento(7, "Vitamina C", "Suplemento vitaminico", 40));

        administrador = new Administrador(1, "Luis", "Luis.admin", "Administrador");
        administrador.registrarAuditoria("Inicio del sistema hospitalario");
    }

    private static void crearInterfaz() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) { }

        frame = new JFrame("Sistema de Gestión Hospital Universitario");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(1050, 680));
        frame.setSize(1220, 760);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());
        frame.add(crearSidebar(), BorderLayout.WEST);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);
        main.add(crearTopbar(), BorderLayout.NORTH);
        content = new JPanel(new BorderLayout());
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(24, 28, 28, 28));
        main.add(content, BorderLayout.CENTER);
        frame.add(main, BorderLayout.CENTER);
        mostrarDashboard();
        frame.setVisible(true);
    }

    private static JPanel crearSidebar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(245, 0));
        side.setBackground(NAVY);
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setBorder(new EmptyBorder(25, 16, 18, 16));

        JLabel brand = new JLabel("HOSPITAL");
        brand.setForeground(WHITE);
        brand.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);
        brand.setBorder(new EmptyBorder(8, 10, 0, 0));
        side.add(brand);

        JLabel brandSubtitle = new JLabel("UNIVERSITARIO");
        brandSubtitle.setForeground(new Color(205, 220, 236));
        brandSubtitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
        brandSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        brandSubtitle.setBorder(new EmptyBorder(1, 10, 30, 0));
        side.add(brandSubtitle);

        side.add(navButton("⌂   Inicio", App::mostrarDashboard));
        side.add(Box.createVerticalStrut(15));
        side.add(sectionLabel("GESTIÓN"));
        side.add(navButton("♙   Pacientes", App::mostrarPacientes));
        side.add(Box.createVerticalStrut(7));
        side.add(navButton("⚕   Médicos", App::mostrarMedicos));
        side.add(Box.createVerticalStrut(7));
        side.add(navButton("▣   Citas médicas", App::mostrarCitas));
        side.add(Box.createVerticalStrut(16));
        side.add(sectionLabel("FARMACIA"));
        side.add(navButton("✚   Medicamentos", App::mostrarMedicamentos));
        side.add(Box.createVerticalStrut(7));
        side.add(navButton("▤   Farmacia", App::mostrarFarmacia));
        side.add(Box.createVerticalGlue());

        side.add(navButton("⏻   Salir", () -> {
            int confirmacion = JOptionPane.showConfirmDialog(frame,
                    "¿Está seguro de que desea salir del sistema?",
                    "Cerrar sesión", JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (confirmacion == JOptionPane.YES_OPTION) {
                frame.dispose();
            }
        }));
        return side;
    }

    private static JLabel sectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(new Color(143, 166, 190));
        label.setFont(new Font("Segoe UI", Font.BOLD, 10));
        label.setBorder(new EmptyBorder(0, 10, 9, 0));
        return label;
    }

    private static JButton navButton(String text, Runnable action) {
        JButton b = new JButton(text);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        b.setPreferredSize(new Dimension(210, 42));
        b.setMinimumSize(new Dimension(190, 42));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setForeground(new Color(28, 48, 70));
        b.setBackground(WHITE);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(true);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 230, 240)),
                new EmptyBorder(0, 13, 0, 8)));
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> action.run());
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(new Color(224, 239, 253));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(WHITE);
            }
        });
        return b;
    }

    private static JPanel crearTopbar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(WHITE);
        top.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(226, 233, 240)),
                new EmptyBorder(17, 28, 17, 28)));
        pageTitle = new JLabel("Panel principal");
        pageTitle.setFont(new Font("Segoe UI", Font.BOLD, 21));
        pageTitle.setForeground(TEXT);
        JLabel status = new JLabel("●  Sistema activo");
        status.setForeground(new Color(36, 145, 99));
        status.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        top.add(pageTitle, BorderLayout.WEST); top.add(status, BorderLayout.EAST);
        return top;
    }

    private static void setPage(String title, JPanel panel) {
        pageTitle.setText(title);
        content.removeAll(); content.add(panel, BorderLayout.CENTER);
        content.revalidate(); content.repaint();
    }

    private static JPanel pagePanel() {
        JPanel p = new JPanel(); p.setBackground(BG);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS)); return p;
    }

    private static void mostrarDashboard() {
        JPanel p = pagePanel();
        JLabel welcome = new JLabel("Bienvenido al sistema hospitalario");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 23));
        welcome.setForeground(TEXT);
        JLabel desc = new JLabel("Resumen general del Departamento de Salud.");
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        desc.setForeground(MUTED);
        p.add(welcome);
        p.add(Box.createVerticalStrut(5));
        p.add(desc);
        p.add(Box.createVerticalStrut(17));

        JPanel cards = new JPanel(new GridLayout(1, 4, 12, 0));
        cards.setOpaque(false);
        cards.setAlignmentX(Component.LEFT_ALIGNMENT);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 91));
        cards.add(statCard("PACIENTES", String.valueOf(gestionPacientes.getPacientes().size()), "♙", new Color(229, 241, 255)));
        cards.add(statCard("MÉDICOS", String.valueOf(gestionMedicos.getMedicos().size()), "⚕", new Color(230, 247, 240)));
        cards.add(statCard("CITAS", String.valueOf(gestionCitas.getCitas().size()), "▣", new Color(250, 241, 225)));
        cards.add(statCard("MEDICAMENTOS", String.valueOf(inventario.getMedicamentos().size()), "✚", new Color(241, 235, 255)));
        p.add(cards);
        p.add(Box.createVerticalStrut(18));

        // Panel informativo único: se elimina el bloque de accesos rápidos.
        JPanel info = whitePanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setAlignmentX(Component.LEFT_ALIGNMENT);
        info.setMaximumSize(new Dimension(Integer.MAX_VALUE, 190));
        info.add(panelHeading("Información del sistema"));
        info.add(infoLine("Centro médico", "Departamento de Salud UTP"));
        info.add(infoLine("Farmacia", farmacia.getNombre()));
        info.add(infoLine("Administrador", "Luis"));
        info.add(infoLine("Estado", "En funcionamiento"));
        p.add(info);
        setPage("Panel principal", p);
    }

    private static JPanel statCard(String title, String value, String icon, Color tint) {
        JPanel card = new JPanel(new BorderLayout(6, 3));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(228, 235, 242)),
                new EmptyBorder(10, 12, 9, 12)));
        JPanel top = new JPanel(new BorderLayout(5, 0));
        top.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 9));
        t.setForeground(MUTED);
        JLabel i = new JLabel(icon, SwingConstants.CENTER);
        i.setOpaque(true);
        i.setBackground(tint);
        i.setForeground(BLUE);
        i.setFont(new Font("Segoe UI", Font.BOLD, 15));
        i.setPreferredSize(new Dimension(30, 30));
        top.add(t, BorderLayout.CENTER);
        top.add(i, BorderLayout.EAST);
        JLabel v = new JLabel(value);
        v.setFont(new Font("Segoe UI", Font.BOLD, 23));
        v.setForeground(TEXT);
        card.add(top, BorderLayout.NORTH);
        card.add(v, BorderLayout.CENTER);
        card.setPreferredSize(new Dimension(165, 84));
        card.setMinimumSize(new Dimension(130, 84));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 91));
        return card;
    }

    private static JPanel whitePanel() {
        JPanel p = new JPanel(); p.setBackground(WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(228, 235, 242)), new EmptyBorder(18, 18, 18, 18)));
        return p;
    }

    private static JLabel panelHeading(String text) {
        JLabel l = new JLabel(text); l.setFont(new Font("Segoe UI", Font.BOLD, 16));
        l.setForeground(TEXT); l.setBorder(new EmptyBorder(0, 0, 16, 0)); return l;
    }

    private static JLabel infoLine(String left, String right) {
        JLabel l = new JLabel("  " + left + "     ·     " + right);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13)); l.setForeground(MUTED);
        l.setBorder(new EmptyBorder(7, 0, 7, 0)); return l;
    }

    private static JButton actionButton(String text, Runnable action) {
        JButton b = new JButton(text); b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42)); b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setBackground(new Color(244, 248, 252)); b.setForeground(BLUE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13)); b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(10, 12, 10, 12)); b.addActionListener(e -> action.run()); return b;
    }

    private static JPanel tablePage(String heading, String description, String[] columns, Object[][] rows,
                                    String buttonText, Runnable buttonAction) {
        JPanel p = pagePanel();
        JLabel h = new JLabel(heading); h.setFont(new Font("Segoe UI", Font.BOLD, 23)); h.setForeground(TEXT);
        JLabel d = new JLabel(description); d.setFont(new Font("Segoe UI", Font.PLAIN, 13)); d.setForeground(MUTED);
        p.add(h); p.add(Box.createVerticalStrut(6)); p.add(d); p.add(Box.createVerticalStrut(18));
        JPanel tableBox = whitePanel(); tableBox.setLayout(new BorderLayout(0, 14));
        JPanel bar = new JPanel(new BorderLayout()); bar.setOpaque(false);
        JLabel total = new JLabel("Registros: " + rows.length); total.setForeground(MUTED);
        // Botón blanco con texto azul oscuro: conserva el recuadro y asegura
        // que la etiqueta sea visible con distintos Look & Feel de Swing.
        JButton add = new JButton(buttonText);
        add.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        add.setOpaque(true);
        add.setContentAreaFilled(true);
        add.setBorderPainted(true);
        add.setBackground(WHITE);
        add.setForeground(new Color(28, 72, 116));
        add.setFont(new Font("Segoe UI", Font.BOLD, 13));
        add.setFocusPainted(false);
        add.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(175, 195, 215), 1),
                new EmptyBorder(9, 15, 9, 15)));
        add.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        add.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                add.setBackground(new Color(239, 246, 253));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                add.setBackground(WHITE);
            }
        });
        add.addActionListener(e -> buttonAction.run());
        bar.add(total, BorderLayout.WEST); bar.add(add, BorderLayout.EAST);
        JTable table = new JTable(new DefaultTableModel(rows, columns) {
            public boolean isCellEditable(int row, int column) { return false; }
        });
        table.setRowHeight(34); table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(TEXT); table.setGridColor(new Color(235, 240, 245));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(242, 246, 250));
        table.getTableHeader().setForeground(TEXT); table.setSelectionBackground(new Color(222, 237, 251));
        tableBox.add(bar, BorderLayout.NORTH); tableBox.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(tableBox); return p;
    }

    private static void mostrarPacientes() {
        List<Paciente> list = gestionPacientes.getPacientes();
        Object[][] rows = new Object[list.size()][4];
        for (int i=0;i<list.size();i++) { Paciente x=list.get(i); rows[i]=new Object[]{x.getId(),x.getNombre(),x.getApellido(),x.getCedula()}; }
        setPage("Gestión de pacientes", tablePage("Pacientes", "Registro y consulta de pacientes del hospital.",
                new String[]{"ID","Nombre","Apellido","Cédula"}, rows, "＋ Registrar paciente", App::registrarPaciente));
    }

    private static void registrarPaciente() {
        JTextField id = field(), nombre = field(), apellido = field(), cedula = field();
        JPanel form = formPanel(new String[]{"ID del paciente","Nombre","Apellido","Cédula"}, new JTextField[]{id,nombre,apellido,cedula});
        int result = JOptionPane.showConfirmDialog(frame, form, "Registrar paciente", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;
        try {
            Paciente nuevo = new Paciente(Integer.parseInt(id.getText().trim()), nombre.getText().trim(), apellido.getText().trim(), cedula.getText().trim());
            gestionPacientes.registrarPaciente(nuevo);
            administrador.registrarAuditoria("Registro de paciente: " + nuevo.getNombre());
            mensaje("Paciente registrado correctamente.", "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            mostrarPacientes();
        } catch (NumberFormatException ex) { error("El ID debe ser un número entero."); }
        catch (IllegalArgumentException ex) { error(ex.getMessage()); }
    }

    private static void mostrarMedicos() {
        List<Medico> list = gestionMedicos.getMedicos(); Object[][] rows = new Object[list.size()][4];
        for (int i=0;i<list.size();i++) { Medico x=list.get(i); rows[i]=new Object[]{x.getId(),x.getNombre()+" "+x.getApellido(),x.getEspecialidad().getNombre(),x.getDepartamento().getNombre()}; }
        setPage("Gestión de médicos", tablePage("Médicos", "Personal médico registrado y sus especialidades.",
                new String[]{"ID","Nombre completo","Especialidad","Departamento"}, rows, "Consultar médicos", App::mostrarMedicos));
    }

    private static void mostrarCitas() {
        List<Cita> list=gestionCitas.getCitas(); Object[][] rows=new Object[list.size()][5];
        for(int i=0;i<list.size();i++){ Cita x=list.get(i); rows[i]=new Object[]{x.getId(),x.getPaciente().getNombre()+" "+x.getPaciente().getApellido(),x.getMedico().getNombre()+" "+x.getMedico().getApellido(),x.getFecha(),x.getHora()}; }
        setPage("Gestión de citas", tablePage("Citas médicas", "Agenda y consulta de citas registradas.",
                new String[]{"ID","Paciente","Médico","Fecha","Hora"}, rows, "＋ Crear cita", App::crearCita));
    }

    private static void crearCita() {
        List<Paciente> pacientes=gestionPacientes.getPacientes();
        if(pacientes.isEmpty()){ error("Primero debe registrar un paciente."); return; }
        Paciente paciente=(Paciente)JOptionPane.showInputDialog(frame,"Seleccione el paciente:","Nueva cita",JOptionPane.QUESTION_MESSAGE,null,pacientes.toArray(),pacientes.get(0));
        if(paciente==null)return;
        String[] motivos={"Consulta general","Consulta infantil","Problema del corazón","Problema de la piel","Problema dental"};
        String motivo=(String)JOptionPane.showInputDialog(frame,"Seleccione el motivo de consulta:","Motivo de consulta",JOptionPane.QUESTION_MESSAGE,null,motivos,motivos[0]);
        if(motivo==null)return;
        String especialidad;
        switch(motivo){case "Consulta general":especialidad="Medicina General";break;case "Consulta infantil":especialidad="Pediatria";break;case "Problema del corazón":especialidad="Cardiologia";break;case "Problema de la piel":especialidad="Dermatologia";break;default:especialidad="Odontologia";}
        List<Medico> disponibles=gestionMedicos.buscarPorEspecialidad(especialidad);
        if(disponibles.isEmpty()){error("No hay médicos disponibles.");return;}
        Medico medico=(Medico)JOptionPane.showInputDialog(frame,"Seleccione el médico:","Médicos disponibles",JOptionPane.QUESTION_MESSAGE,null,disponibles.toArray(),disponibles.get(0));
        if(medico==null)return;
        JTextField fecha=field(), id=field();
        JPanel f=formPanel(new String[]{"Fecha (AAAA-MM-DD)","ID de la cita"},new JTextField[]{fecha,id});
        int r=JOptionPane.showConfirmDialog(frame,f,"Fecha e identificación",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
        if(r!=JOptionPane.OK_OPTION)return;
        try{
            String fechaTxt=fecha.getText().trim();
            List<String> horas=gestionCitas.obtenerHorariosDisponibles(medico.getId(),fechaTxt);
            if(horas.isEmpty()){error("Este médico no tiene horarios disponibles.");return;}
            String hora=(String)JOptionPane.showInputDialog(frame,"Seleccione un horario disponible:","Horarios",JOptionPane.QUESTION_MESSAGE,null,horas.toArray(),horas.get(0));
            if(hora==null)return;
            Cita nueva=new Cita(Integer.parseInt(id.getText().trim()),paciente,medico,fechaTxt,hora);
            gestionCitas.registrarCita(nueva);
            administrador.registrarAuditoria("Registro de cita ID: "+nueva.getId());
            mensaje("Cita registrada correctamente.\n\nPaciente: "+paciente.getNombre()+" "+paciente.getApellido()+"\nMédico: "+medico.getNombre()+" "+medico.getApellido()+"\nFecha: "+fechaTxt+"\nHora: "+hora,"Cita creada",JOptionPane.INFORMATION_MESSAGE);
            mostrarCitas();
        }catch(NumberFormatException ex){error("El ID de la cita debe ser un número entero.");}
        catch(IllegalArgumentException ex){error(ex.getMessage());}
    }

    private static void mostrarMedicamentos() {
        List<Medicamento> list=inventario.getMedicamentos(); Object[][] rows=new Object[list.size()][4];
        for(int i=0;i<list.size();i++){Medicamento x=list.get(i);rows[i]=new Object[]{x.getId(),x.getNombre(),x.getDescripcion(),x.getCantidad()};}
        setPage("Inventario de medicamentos", tablePage("Inventario de farmacia", "Existencias disponibles de medicamentos.",
                new String[]{"ID","Medicamento","Descripción","Existencias"},rows,"Actualizar vista",App::mostrarMedicamentos));
    }

    private static void mostrarFarmacia() {
        JPanel p=pagePanel(); JLabel h=new JLabel("Farmacia");h.setFont(new Font("Segoe UI",Font.BOLD,23));h.setForeground(TEXT);
        JLabel d=new JLabel("Información general del área farmacéutica.");d.setForeground(MUTED);d.setFont(new Font("Segoe UI",Font.PLAIN,13));
        JPanel box=whitePanel();box.setLayout(new BoxLayout(box,BoxLayout.Y_AXIS));
        box.add(panelHeading("Datos de la farmacia"));box.add(infoLine("Nombre",farmacia.getNombre()));box.add(infoLine("ID",String.valueOf(farmacia.getId())));box.add(infoLine("Ubicación",farmacia.getUbicacion()));box.add(infoLine("Inventario",inventario.toString()));
        JButton ver = new JButton("Ver inventario de medicamentos");
        ver.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        ver.setOpaque(true);
        ver.setContentAreaFilled(true);
        ver.setBorderPainted(true);
        ver.setBackground(WHITE);
        ver.setForeground(new Color(28, 72, 116));
        ver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        ver.setFocusPainted(false);
        ver.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(175, 195, 215), 1),
                new EmptyBorder(10, 14, 10, 14)));
        ver.setAlignmentX(Component.LEFT_ALIGNMENT);
        ver.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        ver.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                ver.setBackground(new Color(239, 246, 253));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                ver.setBackground(WHITE);
            }
        });
        ver.addActionListener(e -> mostrarMedicamentos());
        box.add(Box.createVerticalStrut(15));
        box.add(ver);
        p.add(h);p.add(Box.createVerticalStrut(6));p.add(d);p.add(Box.createVerticalStrut(20));p.add(box);setPage("Farmacia",p);
    }

    private static JTextField field(){JTextField f=new JTextField(22);f.setFont(new Font("Segoe UI",Font.PLAIN,13));return f;}
    private static JPanel formPanel(String[] labels,JTextField[] fields){
        JPanel p=new JPanel(new GridBagLayout());p.setBackground(WHITE);GridBagConstraints c=new GridBagConstraints();c.insets=new Insets(7,7,7,7);c.fill=GridBagConstraints.HORIZONTAL;
        for(int i=0;i<labels.length;i++){c.gridx=0;c.gridy=i;c.weightx=0;JLabel l=new JLabel(labels[i]);l.setFont(new Font("Segoe UI",Font.PLAIN,13));p.add(l,c);c.gridx=1;c.weightx=1;p.add(fields[i],c);}return p;
    }
    private static void mensaje(String text,String title,int type){JOptionPane.showMessageDialog(frame,text,title,type);}
    private static void error(String text){mensaje(text,"Atención",JOptionPane.WARNING_MESSAGE);}
}
