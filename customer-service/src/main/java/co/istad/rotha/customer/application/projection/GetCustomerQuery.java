package co.istad.rotha.customer.application.projection;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GetCustomerQuery {
    private Integer pageNumber;
    private Integer pageSize;


}
