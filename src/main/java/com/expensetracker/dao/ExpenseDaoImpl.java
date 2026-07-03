package com.expensetracker.dao;

import com.expensetracker.entity.Expense;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.expensetracker.entity.User;
import java.time.LocalDate;

import java.util.List;

@Repository
public class ExpenseDaoImpl implements ExpenseDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Expense expense) {

        Session session = sessionFactory.getCurrentSession();
        session.persist(expense);

    }

    @Override
    public List<Expense> findAll() {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery("FROM Expense", Expense.class).list();

    }

    @Override
    public Expense findById(Long id) {

        Session session = sessionFactory.getCurrentSession();

        return session.get(Expense.class, id);

    }

    @Override
    public void update(Expense expense) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(expense);

    }

    @Override
    public void delete(Expense expense) {

        Session session = sessionFactory.getCurrentSession();

        session.remove(expense);

    }

    @Override
    public List<Expense> findByUser(User user) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                        "FROM Expense WHERE user = :user",
                        Expense.class)
                .setParameter("user", user)
                .list();
    }

    @Override
    public long getTotalExpenses(User user) {

        Session session = sessionFactory.getCurrentSession();

        Long count = session.createQuery(

                        "SELECT COUNT(e) FROM Expense e WHERE e.user = :user",

                        Long.class)

                .setParameter("user", user)

                .uniqueResult();

        return count == null ? 0 : count;

    }

    @Override
    public Double getTotalAmount(User user) {

        Session session = sessionFactory.getCurrentSession();

        Double total = session.createQuery(
                        "SELECT SUM(e.amount) FROM Expense e WHERE e.user = :user",
                        Double.class)
                .setParameter("user", user)
                .uniqueResult();

        return total == null ? 0.0 : total;
    }

    @Override
    public Double getTodayExpense(User user) {

        Session session = sessionFactory.getCurrentSession();

        Double total = session.createQuery(
                        "SELECT SUM(e.amount) FROM Expense e " +
                                "WHERE e.user = :user AND e.expenseDate = :today",
                        Double.class)
                .setParameter("user", user)
                .setParameter("today", java.time.LocalDate.now())
                .uniqueResult();

        return total == null ? 0.0 : total;
    }

    @Override
    public Double getMonthlyExpense(User user) {

        Session session = sessionFactory.getCurrentSession();

        LocalDate firstDay = LocalDate.now().withDayOfMonth(1);
        LocalDate lastDay = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());

        Double total = session.createQuery(
                        "SELECT SUM(e.amount) FROM Expense e " +
                                "WHERE e.user = :user " +
                                "AND e.expenseDate BETWEEN :startDate AND :endDate",
                        Double.class)
                .setParameter("user", user)
                .setParameter("startDate", firstDay)
                .setParameter("endDate", lastDay)
                .uniqueResult();

        return total == null ? 0.0 : total;
    }

    @Override
    public Double getHighestExpense(User user) {

        Session session = sessionFactory.getCurrentSession();

        Double highest = session.createQuery(
                        "SELECT MAX(e.amount) FROM Expense e WHERE e.user = :user",
                        Double.class)
                .setParameter("user", user)
                .uniqueResult();

        return highest == null ? 0.0 : highest;
    }

    @Override
    public Double getLowestExpense(User user) {

        Session session = sessionFactory.getCurrentSession();

        Double lowest = session.createQuery(
                        "SELECT MIN(e.amount) FROM Expense e WHERE e.user = :user",
                        Double.class)
                .setParameter("user", user)
                .uniqueResult();

        return lowest == null ? 0.0 : lowest;
    }

    @Override
    public Double getAverageExpense(User user) {

        Session session = sessionFactory.getCurrentSession();

        Double average = session.createQuery(
                        "SELECT AVG(e.amount) FROM Expense e WHERE e.user = :user",
                        Double.class)
                .setParameter("user", user)
                .uniqueResult();

        return average == null ? 0.0 : average;
    }

    @Override
    public List<Expense> findByCategory(User user, String category) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                        "FROM Expense WHERE user = :user AND category = :category",
                        Expense.class)
                .setParameter("user", user)
                .setParameter("category", category)
                .list();
    }

    @Override
    public List<Expense> findByDateRange(User user,
                                         LocalDate start,
                                         LocalDate end) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                        "FROM Expense WHERE user = :user " +
                                "AND expenseDate BETWEEN :start AND :end",
                        Expense.class)
                .setParameter("user", user)
                .setParameter("start", start)
                .setParameter("end", end)
                .list();
    }

    @Override
    public List<Expense> findByTitle(User user, String title) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                        "FROM Expense WHERE user = :user AND title LIKE :title",
                        Expense.class)
                .setParameter("user", user)
                .setParameter("title", "%" + title + "%")
                .list();
    }

    @Override
    public List<Expense> findByPaymentMode(User user, String paymentMode) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                        "FROM Expense WHERE user = :user AND paymentMode = :paymentMode",
                        Expense.class)
                .setParameter("user", user)
                .setParameter("paymentMode", paymentMode)
                .list();
    }

    @Override
    public List<Expense> findByAmountRange(User user,
                                           Double min,
                                           Double max) {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                        "FROM Expense WHERE user = :user " +
                                "AND amount BETWEEN :min AND :max",
                        Expense.class)
                .setParameter("user", user)
                .setParameter("min", min)
                .setParameter("max", max)
                .list();
    }
}
