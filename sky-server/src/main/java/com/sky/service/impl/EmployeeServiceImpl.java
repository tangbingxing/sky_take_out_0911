package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.PasswordConstant;
import com.sky.constant.StatusConstant;
import com.sky.context.BaseContext;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.dto.PasswordEditDTO;
import com.sky.entity.Employee;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.EmployeeMapper;
import com.sky.result.PageResult;
import com.sky.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    /**
     * 员工登录
     *
     * @param employeeLoginDTO
     * @return
     */
    public Employee login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        Employee employee = employeeMapper.getByUsername(username);

        //2、处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (employee == null) {
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        //密码比对
        //完善登录：需要进行md5加密，然后再进行比对
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(employee.getPassword())) {
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        if (employee.getStatus() == StatusConstant.DISABLE) {
            //账号被锁定
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        //3、返回实体对象
        return employee;
    }

    /**
     * 新增员工
     * @param employeeDTO
     */
    @Override
    public void save(EmployeeDTO employeeDTO) {
        log.info("EmployeeServiceImpl==>线程ID:{}", Thread.currentThread().getId());
        Employee employee = new Employee();
        // 1.补充基础属性：创建时间、更新时间、创建人、更新人
        BeanUtils.copyProperties(employeeDTO, employee);    //浅拷贝
        employee.setStatus(StatusConstant.ENABLE);          //状态设置为启用

        // 2.补充密码字段：通过md5加密再补充  默认密码是123456
        employee.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));

        // 3.调用mapper的新增方法
        employeeMapper.insert(employee);
    }

    /**
     * 分页查询--使用分页插件--需要确保导入分页插件依赖
     * @param employeePageQueryDTO
     * @return
     */
    @Override
    public PageResult page(EmployeePageQueryDTO employeePageQueryDTO) {

        // 1.设置分页参数 PageHelper.startPage...
        PageHelper.startPage(employeePageQueryDTO.getPage(), employeePageQueryDTO.getPageSize());

        // 2.调用mapper的条件查询 Page<>
        Page<Employee> p = employeeMapper.page(employeePageQueryDTO.getName());

        // 3.封装分页对象PageResult，并返回
        return new PageResult(p.getTotal(), p.getResult());
    }

    /**
     * 启用禁用员工
     * @param status
     * @param id
     */
    @Override
    public void enableOrDisable(Integer status, Long id) {
        //1.构造员工对象，补充基础属性
        Employee employee = Employee.builder()
                .id(id)
                .status(status)
                .build();

        //2.调用mapper，更新员工状态
        employeeMapper.update(employee);
    }

    /**
     * 根据id查询员工
     * @param id
     * @return
     */
    @Override
    public Employee getById(Long id) {
        return employeeMapper.selectById(id);
    }

    /**
     * 更新员工
     * @param employeeDTO
     */
    @Override
    public void update(EmployeeDTO employeeDTO) {
        //1.构造Employee对象，将employeeDTO的值复制给Employee对象
        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeDTO, employee);

        //3.调用mapper更新方法
        employeeMapper.update(employee);
    }

    /**
     * 修改密码
     * @param passwordEditDTO
     */
    @Override
    public void editPassword(PasswordEditDTO passwordEditDTO) {
        //1.获取新密码和旧密码
        String oldPassword = passwordEditDTO.getOldPassword();
        String newPassword = passwordEditDTO.getNewPassword();

        //2.获取当前登录员工id,并根据员工id查询数据库获取密码
        Long empId = BaseContext.getCurrentId();
        Employee emp = employeeMapper.selectById(empId);
        //3.判断输入的旧密码是否正确
        if (!emp.getPassword().equals(DigestUtils.md5DigestAsHex(oldPassword.getBytes()))) {
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        //4.将新密码进行MD5加密
        newPassword = DigestUtils.md5DigestAsHex(newPassword.getBytes());

        //5.构造employee对象
        Employee employee = Employee.builder()
                .id(empId)
                .password(newPassword)
                .updateTime(LocalDateTime.now())
                .updateUser(empId)
                .build();

        //6.调用mapper更新方法，修改员工密码
        employeeMapper.update(employee);
    }

}
