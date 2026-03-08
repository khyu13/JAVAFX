package org.example.pruebafx.service;

import org.example.pruebafx.dao.UserDAO;
import org.example.pruebafx.model.User;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    public User login(String email, String password) {

        User user = userDAO.findByEmail(email);

        if (user == null)
            throw new IllegalArgumentException("Usuario no encontrado");

        if (!user.getPassword().equals(password))
            throw new IllegalArgumentException("Contraseña incorrecta");

        return user;
    }

    public User register(String name, String email,
                         String phone, String pass, String confirm) {

        if (!pass.equals(confirm))
            throw new IllegalArgumentException("Las contraseñas no coinciden");

        if (userDAO.findByEmail(email) != null)
            throw new IllegalArgumentException("El usuario ya existe");

        User user = new User(name, email, phone, pass);

        userDAO.save(user);

        return user;
    }
}